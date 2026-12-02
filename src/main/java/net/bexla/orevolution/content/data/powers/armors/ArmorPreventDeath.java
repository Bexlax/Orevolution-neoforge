package net.bexla.orevolution.content.data.powers.armors;

import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.types.packets.AvoidDeathEffectPayload;
import net.bexla.orevolution.content.types.power.armor.ArmorPowerMobEffects;
import net.bexla.orevolution.init.RegMobEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringUtil;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;
import org.apache.commons.lang3.math.Fraction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArmorPreventDeath extends ArmorPowerMobEffects {
    private final float recoveredHealth;
    private final int extrIFrames;
    private final double armorDamagePercent;

    public ArmorPreventDeath(String tooltip_wearer_id, IConditional conditional, int duration, int amplifier, List<Holder<MobEffect>> afterDeathEffects, float recoveredHealth, int extrIFrames, double armorDamagePercent) {
        super("", tooltip_wearer_id, conditional, duration, amplifier, null, afterDeathEffects);
        this.recoveredHealth = recoveredHealth;
        this.extrIFrames = extrIFrames;
        this.armorDamagePercent = armorDamagePercent;
    }

    public ArmorPreventDeath(String tooltip_wearer_id, IConditional conditional, int duration, int amplifier, Holder<MobEffect> afterDeathEffect, float recoveredHealth, int extrIFrames, double armorDamagePercent) {
        super("", tooltip_wearer_id, conditional, duration, amplifier, null, afterDeathEffect);
        this.recoveredHealth = recoveredHealth;
        this.extrIFrames = extrIFrames;
        this.armorDamagePercent = armorDamagePercent;
    }

    @Override
    public List<Component> appendTooltip(ItemStack stack, Level level, List<Component> lines) {
        List<Component> tips = super.appendTooltip(stack, level, lines);
        Component timeComponent = extrIFrames == -1
                ? Component.translatable("effect.duration.infinite")
                : Component.literal(StringUtil.formatTickDuration(extrIFrames, level.tickRateManager().tickrate()));

        if(extrIFrames > 0) {
            tips.add(Component.translatable("helper.orevolution.list",
                    RegMobEffects.INVULNERABLE.value().getDisplayName().getString(),
                    (OrevolutionConfig.CLIENT.displayEffectDurationTooltip.get() ?
                            "(" + timeComponent.getString() + ")" : "")
            ).withStyle(ChatFormatting.AQUA));

        }

        return tips;
    }

    @Override
    public boolean onDeath(LivingEntity wearer, DamageSource source) {
        for(Holder<MobEffect> effect : this.effectsPlayer) {
            if(!wearer.hasEffect(effect)) continue;

            return wearer.hasEffect(effect);
        }

        PacketDistributor.sendToPlayer((ServerPlayer) wearer, new AvoidDeathEffectPayload(wearer.getId(), recoveredHealth));
        wearer.setHealth(recoveredHealth);
        wearer.addEffect(new MobEffectInstance(RegMobEffects.INVULNERABLE, extrIFrames, 0, false, true));
        applyAllEffects(wearer);

        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                EquipmentSlot.LEGS, EquipmentSlot.FEET
        }) {
            ItemStack piece = wearer.getItemBySlot(slot);

            int dmg = (int)(piece.getMaxDamage() * armorDamagePercent);
            if(dmg > (piece.getMaxDamage() - piece.getDamageValue())) {
                wearer.level().playSound(
                        null,
                        wearer.getX(),
                        wearer.getY(),
                        wearer.getZ(),
                        piece.getBreakingSound(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            piece.hurtAndBreak((int)(piece.getMaxDamage() * armorDamagePercent), wearer, slot);
        }

        return true;
    }
}
