package net.bexla.orevolution.content.types.power.tool;

import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.ArrayList;
import java.util.List;

public class ToolPowerMobEffects extends OrevolutionToolPower {
    protected final boolean forceEffect;

    protected final List<Holder<MobEffect>> effectsTarget;
    protected final List<Holder<MobEffect>> effectsAttacker;
    protected final int duration;
    protected final int amplifier;
    protected final String tooltip_attacker_id;

    public ToolPowerMobEffects(String tooltip_target_id, String tooltip_attacker_id, IConditional conditional, int duration, int amplifier, List<Holder<MobEffect>> effectTarget, List<Holder<MobEffect>> effectAttacker) {
        this(tooltip_target_id, tooltip_attacker_id, conditional, false,
                duration, amplifier, effectTarget, effectAttacker);
    }

    public ToolPowerMobEffects(String tooltip_target_id, String tooltip_attacker_id, IConditional conditional, int duration, int amplifier, Holder<MobEffect> effectTarget, Holder<MobEffect> effectAttacker) {
        this(tooltip_target_id, tooltip_attacker_id, conditional, false,
                duration, amplifier, effectTarget, effectAttacker);
    }

    public ToolPowerMobEffects(String tooltip_target_id, String tooltip_attacker_id, IConditional conditional, boolean forceEffect, int duration, int amplifier, Holder<MobEffect> effectTarget, Holder<MobEffect> effectAttacker) {
        this(tooltip_target_id, tooltip_attacker_id, conditional, forceEffect, duration, amplifier,
                effectTarget != null ? List.of(effectTarget) : List.of(),
                effectAttacker != null ? List.of(effectAttacker) : List.of());
    }

    public ToolPowerMobEffects(String tooltip_target_id, String tooltip_attacker_id, IConditional conditional, boolean forceEffect, int duration, int amplifier, List<Holder<MobEffect>> effectTarget, List<Holder<MobEffect>> effectAttacker) {
        super(tooltip_target_id, conditional);

        this.tooltip_attacker_id = tooltip_attacker_id;
        this.effectsTarget = effectTarget != null ? effectTarget : List.of();
        this.effectsAttacker = effectAttacker != null ? effectAttacker : List.of();
        this.duration = duration;
        this.amplifier = amplifier;
        this.forceEffect = forceEffect;
    }

    @Override
    public List<Component> appendTooltip(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        List<Component> tips = new ArrayList<>();
        MutableComponent condition = conditional.value();

        Component timeComponent = duration == -1
                ? Component.translatable("effect.duration.infinite")
                : Component.literal(StringUtil.formatTickDuration(duration, context.tickRate()));

        OrevolutionUtils.displayEffectTip(tips, objects, condition,
                timeComponent, effectsAttacker, duration, amplifier, tooltip_id);
        OrevolutionUtils.displayEffectTip(tips, objects, condition,
                timeComponent, effectsTarget, duration, amplifier, tooltip_id);

        return tips;
    }
}