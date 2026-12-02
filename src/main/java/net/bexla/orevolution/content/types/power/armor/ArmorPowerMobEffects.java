package net.bexla.orevolution.content.types.power.armor;

import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class ArmorPowerMobEffects extends OrevolutionArmorPower {
    protected final List<Holder<MobEffect>> effectsMob;
    protected final List<Holder<MobEffect>> effectsPlayer;
    protected final int duration;
    protected final int amplifier;
    protected final String tooltip_wearer_id;

    public ArmorPowerMobEffects(String tooltip_target_id, String tooltip_wearer_id, IConditional conditional, int duration, int amplifier, List<Holder<MobEffect>> effectsMob, List<Holder<MobEffect>> effectsPlayer) {
        super(tooltip_target_id, conditional);
        this.effectsMob = effectsMob != null? effectsMob : List.of();
        this.effectsPlayer = effectsPlayer != null? effectsPlayer : List.of();
        this.duration = duration;
        this.amplifier = amplifier;
        this.tooltip_wearer_id = tooltip_wearer_id;
    }

    public ArmorPowerMobEffects(String tooltip_target_id, String tooltip_wearer_id, IConditional conditional, int duration, int amplifier, Holder<MobEffect> effectsMob, Holder<MobEffect> effectsPlayer) {
        super(tooltip_target_id, conditional);
        this.effectsMob = effectsMob != null? List.of(effectsMob) : List.of();
        this.effectsPlayer = effectsPlayer != null? List.of(effectsPlayer) : List.of();
        this.duration = duration;
        this.amplifier = amplifier;
        this.tooltip_wearer_id = tooltip_wearer_id;
    }

    @Override
    public List<Component> appendTooltip(ItemStack stack, Level level, List<Component> lines) {
        List<Component> tips = new ArrayList<>();
        Object[] objects = addTooltipValue();
        MutableComponent condition = conditional.value();

        Component timeComponent = duration == -1
                ? Component.translatable("effect.duration.infinite")
                : Component.literal(StringUtil.formatTickDuration(duration, level.tickRateManager().tickrate()));

        OrevolutionUtils.displayEffectTip(tips, objects, condition,
                timeComponent, effectsMob, duration, amplifier, tooltip_id);
        OrevolutionUtils.displayEffectTip(tips, objects, condition,
                timeComponent, effectsPlayer, duration, amplifier, tooltip_wearer_id);

        return tips;
    }

    public void applyAllEffects(LivingEntity wearer, LivingEntity target) {
        if(!effectsMob.isEmpty()) {
            for(Holder<MobEffect> p : effectsMob) {
                if(target.hasEffect(p)) {
                    if(target.getEffect(p).getDuration() > duration / 4) continue;
                }
                target.addEffect(new MobEffectInstance(p, duration, amplifier, OrevolutionConfig.CLIENT.displayParticleEffectsFromArmor.get(), OrevolutionConfig.CLIENT.displayEffectsFromArmor.get()));
            }
        }

        applyAllEffects(wearer);
    }

    public void applyAllEffects(LivingEntity wearer) {
        if(!effectsPlayer.isEmpty()) {
            for(Holder<MobEffect> p : effectsPlayer) {
                if(wearer.hasEffect(p)) {
                    if(wearer.getEffect(p).getDuration() > duration / 4) continue;
                }
                wearer.addEffect(new MobEffectInstance(p, duration, amplifier, OrevolutionConfig.CLIENT.displayParticleEffectsFromArmor.get(), OrevolutionConfig.CLIENT.displayEffectsFromArmor.get()));
            }
        }
    }

}