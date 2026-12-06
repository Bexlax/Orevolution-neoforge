package net.bexla.orevolution.content.data.powers.tools;

import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.interfaces.IToolPower;
import net.bexla.orevolution.content.types.power.tool.OrevolutionToolPower;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public class ToolMultiPower extends OrevolutionToolPower {
    private final List<IToolPower> powers;

    public ToolMultiPower(List<IToolPower> powers) {
        super("", IConditional.always());
        this.powers = powers;
    }

    public float onHitEntity(ItemStack stack, LivingEntity target, LivingEntity attacker, DamageSource source, float dmgAmount) {
        for(IToolPower p : this.powers) {
            return p.onHitEntity(stack, target, attacker, source, dmgAmount);
        }
        return super.onHitEntity(stack, target, attacker, source, dmgAmount);
    }

    public boolean onMineBlock(ItemStack stack, Level level, BlockPos pos, LivingEntity player, BlockState state, boolean preBreak) {
        for(IToolPower p : this.powers) {
            return p.onMineBlock(stack, level, pos, player, state, preBreak);
        }
        return false;
    }

    public List<ItemEntity> onMineBlock(ItemStack stack, Level level, BlockPos pos, LivingEntity player, BlockState state, List<ItemEntity> drops) {
        for(IToolPower p : this.powers) {
            return p.onMineBlock(stack, level, pos, player, state, drops);
        }
        return drops;
    }

    public int onMineBlock(ItemStack stack, Level level, BlockPos pos, LivingEntity player, BlockState state, int xpToDrop) {
        for(IToolPower p : this.powers) {
            return p.onMineBlock(stack, level, pos, player, state, xpToDrop);
        }
        return xpToDrop;
    }

    public void onInventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        for(IToolPower p : this.powers) {
            p.onInventoryTick(stack, level, entity, slot, selected);
        }
    }

    @Override
    public List<Component> appendTooltip(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        List<Component> tips = new ArrayList<>();
        if(Screen.hasAltDown()) {
            for (int i = 0; i < this.powers.size(); i++) {
                IToolPower p = this.powers.get(i);
                List<Component> powerTips = p.appendTooltip(stack, context, tooltipComponents, tooltipFlag);

                if(i != this.powers.size() - 1) {
                    powerTips.addLast(Component.empty());
                }

                tips.addAll(powerTips);
            }
        }
        else {
            tips.add(Component.translatable("power.orevolution.press_key_power", Component.translatable("key.keyboard.left.alt").getString()).withStyle(ChatFormatting.DARK_GRAY));
        }
        return tips;
    }
}
