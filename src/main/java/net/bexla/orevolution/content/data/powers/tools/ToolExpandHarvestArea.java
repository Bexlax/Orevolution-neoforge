package net.bexla.orevolution.content.data.powers.tools;

import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.types.power.tool.OrevolutionToolPower;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.common.ItemAbility;

import java.util.List;

public class ToolExpandHarvestArea extends OrevolutionToolPower {
    public final int radius;
    public final double leniency;

    public ToolExpandHarvestArea(String tooltip_id, IConditional conditional, int radius, double leniency) {
        super(tooltip_id, conditional);
        this.radius = radius;
        this.leniency = leniency;
    }

    @Override
    public List<MutableComponent> ctrlTooltip() {
        return OrevolutionConfig.POWERS.steelEfficiencyNerf.get() != 1 ? List.of(
                Component.translatable("power.orevolution.explanation.multi_break"),
                Component.translatable("power.orevolution.explanation.efficiency_nerf", OrevolutionConfig.POWERS.steelEfficiencyNerf.get()),
                Component.translatable("power.orevolution.explanation.efficiency_nerf_full", OrevolutionConfig.POWERS.steelEfficiencyNerf.get() * 9)
        ) : null;
    }

    @Override
    public InteractionResult useOnContext(ItemStack stack, Player player, InteractionHand hand, BlockHitResult hitResult, InteractionResult result) {
        if (result.consumesAction()) return result;

        Level level = player.level();
        BlockPos center = hitResult.getBlockPos();
        Direction face = hitResult.getDirection();

        if (player.isCreative()) return result;

        List<ItemAbility> abilities = ItemAbility.getActions().stream().filter(stack::canPerformAction).toList();

        if (abilities.isEmpty()) return result;

        int blocksModified = 0;

        BlockState centerState = level.getBlockState(center);

        UseOnContext centerContext = new UseOnContext(
                level,
                player,
                hand,
                stack,
                hitResult
        );

        boolean centerAffected = abilities.stream().anyMatch(ability -> {
            BlockState modified = centerState.getToolModifiedState(
                    centerContext,
                    ability,
                    false
            );

            return modified != null && !modified.equals(centerState);
        });

        if (!centerAffected) return result;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                int ox = 0;
                int oy = 0;
                int oz = 0;

                switch (face) {
                    case UP, DOWN -> {
                        ox = dx;
                        oz = dy;
                    }
                    case NORTH, SOUTH -> {
                        ox = dx;
                        oy = dy;
                    }
                    case EAST, WEST -> {
                        oz = dx;
                        oy = dy;
                    }
                }

                BlockPos targetPos = center.offset(ox, oy, oz);
                BlockState state = level.getBlockState(targetPos);

                if (state.isAir()) continue;

                BlockHitResult targetHit = new BlockHitResult(hitResult.getLocation().add(ox, oy, oz), face, targetPos, hitResult.isInside());
                UseOnContext targetContext = new UseOnContext(level, player, hand, stack, targetHit);

                BlockState modified = null;

                for (ItemAbility ability : abilities) {
                    modified = state.getToolModifiedState(targetContext, ability, false);

                    if (modified != null && !modified.equals(state)) {
                        break;
                    }

                    modified = null;
                }

                if (modified == null) continue;

                if (!level.isClientSide) {
                    level.setBlock(targetPos, modified, 11);

                    level.gameEvent(
                            GameEvent.BLOCK_CHANGE,
                            targetPos,
                            GameEvent.Context.of(player, modified)
                    );
                }

                blocksModified++;
            }
        }

        if (blocksModified > 0) {
            if (!level.isClientSide) {
                stack.hurtAndBreak(blocksModified, player, LivingEntity.getSlotForHand(hand));
            }

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return result;
    }

    private static final ThreadLocal<Boolean> AREA_MINING = ThreadLocal.withInitial(() -> false); // GOD DAMNIT

    @Override
    public boolean onMineBlock(ItemStack stack, Level level, BlockPos pos, LivingEntity entity, BlockState state, boolean preBreak) {
        if (AREA_MINING.get()) return super.onMineBlock(stack, level, pos, entity, state, preBreak);
        if (!(entity instanceof ServerPlayer player)) return super.onMineBlock(stack, level, pos, entity, state, preBreak);
        if (!getCondition(stack, state, level, player, null)) return super.onMineBlock(stack, level, pos, player, state, preBreak);

        HitResult hit = player.pick(20.0D, 0.0F, false);
        if (!(hit instanceof BlockHitResult blockHit) || !blockHit.getBlockPos().equals(pos)) return super.onMineBlock(stack, level, pos, player, state, preBreak);

        Direction face = blockHit.getDirection();
        BlockPos.MutableBlockPos targetPos = new BlockPos.MutableBlockPos();

        Holder<Enchantment> efficiency = level.registryAccess()
                .registryOrThrow(Registries.ENCHANTMENT)
                .getHolderOrThrow(Enchantments.EFFICIENCY);
        int efficLevel = stack.getEnchantmentLevel(efficiency);
        int extraDamage = OrevolutionConfig.POWERS.steelEfficiencyNerf.get() != 1 && efficLevel > 0
                ? efficLevel * OrevolutionConfig.POWERS.steelEfficiencyNerf.get() : 1;

        AREA_MINING.set(true);

        try {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    if (dx == 0 && dy == 0) continue;

                    int ox = 0, oy = 0, oz = 0;

                    switch (face) {
                        case UP, DOWN -> {
                            ox = dx;
                            oz = dy;
                        }
                        case NORTH, SOUTH -> {
                            ox = dx;
                            oy = dy;
                        }
                        case EAST, WEST -> {
                            oz = dx;
                            oy = dy;
                        }
                    }

                    targetPos.set(pos.getX() + ox, pos.getY() + oy, pos.getZ() + oz);

                    BlockState targetState = level.getBlockState(targetPos);

                    if (targetState.isAir()
                            || !stack.isCorrectToolForDrops(targetState)
                            || targetState.getDestroySpeed(level, targetPos) < 0
                            || (targetState.getDestroySpeed(level, targetPos) - leniency) > state.getDestroySpeed(level, pos))
                        continue;

                    if (player.gameMode.destroyBlock(targetPos))
                        stack.hurtAndBreak(extraDamage, player, EquipmentSlot.MAINHAND);
                }
            }
        } finally {
            AREA_MINING.set(false);
        }

        return super.onMineBlock(stack, level, pos, player, state, preBreak);
    }
}
