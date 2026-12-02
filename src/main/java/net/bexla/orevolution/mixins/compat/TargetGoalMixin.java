package net.bexla.orevolution.mixins.compat;

import com.teamabnormals.caverns_and_chasms.core.other.CCTiers;
import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.data.ModList;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TargetGoal.class)
public abstract class TargetGoalMixin {

    @Shadow
    @Final
    protected Mob mob;

    @Inject(method = "getFollowDistance", at = @At("RETURN"), cancellable = true)
    private void orevolution$expandSanguineFollowRange(CallbackInfoReturnable<Double> cir) {
        if (mob.getTarget() instanceof Player player && OrevolutionUtils.isWearingFullSet(player, CCTiers.CCArmorMaterials.SANGUINE)) {
            cir.setReturnValue(mob.getAttributeValue(Attributes.FOLLOW_RANGE) * OrevolutionConfig.MODCOMPAT.sanguineVisibility.get());
        }
    }
}