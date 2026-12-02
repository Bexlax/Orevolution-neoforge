package net.bexla.orevolution.mixins.compat;


import com.teamabnormals.caverns_and_chasms.core.other.CCTiers;
import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.data.ModList;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.util.Comparator;

@Mixin(NearestAttackableTargetGoal.class)
public abstract class NearestAttackableTargetGoalMixin<T extends LivingEntity> {

    @Shadow
    @Final
    protected Class<T> targetType;

    @Shadow
    @Nullable
    protected LivingEntity target;

    @Shadow
    protected TargetingConditions targetConditions;

    @Shadow
    protected abstract AABB getTargetSearchArea(double targetDistance);

    @Inject(method = "findTarget", at = @At("RETURN"))
    private void orevolution$prioritizeSanguinePlayers(CallbackInfo ci) {
        if (targetType != Player.class && targetType != ServerPlayer.class) return;

        Mob mob = ((TargetGoalAccessor) this).orevolution$getMob();

        double multiplier = OrevolutionConfig.MODCOMPAT.sanguineVisibility.get();
        if (multiplier == 1.0) return;

        double baseRange = mob.getAttributeValue(Attributes.FOLLOW_RANGE);
        double expandedRange = baseRange * multiplier;

        TargetingConditions conditions = targetConditions.copy()
                .range(expandedRange);

        Player preferredTarget = mob.level().getEntitiesOfClass(
                        Player.class,
                        getTargetSearchArea(expandedRange),
                        player -> OrevolutionUtils.isWearingFullSet(
                                player,
                                CCTiers.CCArmorMaterials.SANGUINE
                        )
                                && mob.distanceToSqr(player) <= expandedRange * expandedRange
                                && conditions.test(mob, player)
                )
                .stream()
                .min(Comparator.comparingDouble(mob::distanceToSqr))
                .orElse(null);

        if (preferredTarget != null) {
            target = preferredTarget;
        }
    }
}