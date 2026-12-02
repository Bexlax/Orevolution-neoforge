package net.bexla.orevolution.content.data.powers.tools;

import net.bexla.orevolution.content.data.utility.DuplicationUtils;
import net.bexla.orevolution.content.data.utility.OrevolutionTags;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.types.power.tool.OrevolutionToolPower;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;

import java.util.List;

public class ToolIncreaseDrops extends OrevolutionToolPower {
    private final int extraDrops;
    private final double baseChance;

    public ToolIncreaseDrops(String tooltip_id, IConditional conditional, int extraDrops, double baseChance) {
        super(tooltip_id, conditional);
        this.extraDrops = extraDrops;
        this.baseChance = baseChance;
    }

    @Override
    public Object[] addTooltipValue() {
        return new Object[] {
                displayChance(0.1),
                displayChance(2)
        };
    }

    @Override
    public List<MutableComponent> ctrlTooltip() {
        return List.of(
                Component.translatable("power.orevolution.explanation." + tooltip_id),
                Component.translatable("power.orevolution.explanation.double_chance", displayChance(2)),
                Component.translatable("power.orevolution.explanation.normal_chance", displayChance(1)),
                Component.translatable("power.orevolution.explanation.uncommon_chance", displayChance(0.5)),
                Component.translatable("power.orevolution.explanation.ore_chance", displayChance(0.2)),
                Component.translatable("power.orevolution.explanation.rare_chance", displayChance(0.66)),
                Component.translatable("power.orevolution.explanation.no_chance")
        );
    }

    private Object displayChance(double op) {
        return Math.round(baseChance * 100.0D * op) + "%";
    }

    @Override
    public List<ItemEntity> onMineBlock(ItemStack stack, Level level, BlockPos pos, LivingEntity entity, BlockState state, List<ItemEntity> drops) {
        if (!getCondition(stack, state, level, entity, null)) return super.onMineBlock(stack, level, pos, entity, state, drops);

        if (!state.requiresCorrectToolForDrops() || stack.isCorrectToolForDrops(state)) {
            double chance = baseChance;

            if (DuplicationUtils.hasDuplicationType(DuplicationUtils.Type.NEVER, state)) {
                chance = 0;
            } else if (DuplicationUtils.hasDuplicationType(DuplicationUtils.Type.DOUBLE, state)) {
                chance = baseChance * 2;
            } else if (DuplicationUtils.hasDuplicationType(DuplicationUtils.Type.RARE, state)) {
                chance = baseChance / 15;
            } else if (DuplicationUtils.hasDuplicationType(DuplicationUtils.Type.ORES, state)) {
                chance = baseChance / 5;
            } else if (DuplicationUtils.hasDuplicationType(DuplicationUtils.Type.UNCOMMON, state)) {
                chance = baseChance / 2;
            }

            DuplicationUtils.addDrops(level, drops, chance, extraDrops);
        }

        return super.onMineBlock(stack, level, pos, entity, state, drops);
    }
}
