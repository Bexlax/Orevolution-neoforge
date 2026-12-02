package net.bexla.orevolution.content.types;

import com.google.common.collect.HashBiMap;
import net.bexla.orevolution.content.data.Corrode;
import net.bexla.orevolution.events.MiscSubscriber;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.datamaps.DataMapsUpdatedEvent;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

// Credits to Oreganized (Team Galena)
// Adapted from https://github.com/TeamGalena/oreganized/blob/main/1.21.x/modules/argentum/src/main/java/galena/oreganized/argentum/world/TarnishBlockManager.java
@EventBusSubscriber
public class CorrosionManager {

    private static final Map<Block, Block> INVERSE = HashBiMap.create();
    private static final Set<Block> PRISTINE = new HashSet<>();

    @SubscribeEvent
    private static void reload(DataMapsUpdatedEvent event) {
        event.ifRegistry(Registries.BLOCK, registry -> {
            var map = registry.getDataMap(MiscSubscriber.CORRODIBLES);

            PRISTINE.clear();
            var stages = new HashSet<Block>();

            map.forEach((key, tarnishable) -> {
                var block = BuiltInRegistries.BLOCK.get(key);
                stages.add(tarnishable.nextStage());
                INVERSE.put(tarnishable.nextStage(), block);
                PRISTINE.add(block);
            });

            PRISTINE.removeAll(stages);
        });
    }

    public static boolean isPristine(Block b) {
        return PRISTINE.contains(b);
    }

    public static Optional<Block> next(Holder<Block> block) {
        return Optional.ofNullable(block.getData(MiscSubscriber.CORRODIBLES))
                .map(Corrode::nextStage);
    }

    public static Optional<BlockState> next(BlockState state) {
        return next(state.getBlockHolder())
                .map(it -> it.withPropertiesOf(state));
    }

    public static Optional<Block> previous(Holder<Block> block) {
        return Optional.ofNullable(INVERSE.get(block.value()));
    }

    public static Optional<BlockState> previous(BlockState state) {
        return previous(state.getBlockHolder())
                .map(it -> it.withPropertiesOf(state));
    }

    public static boolean canCorrode(Holder<Block> block) {
        return block.getData(MiscSubscriber.CORRODIBLES) != null;
    }

    public static boolean canPolish(Holder<Block> block) {
        return previous(block).isPresent();
    }

    public static boolean tryCorrosion(BlockPos pos, Level level) {
        if (!level.isLoaded(pos)) return false;

        var state = level.getBlockState(pos);

        return CorrosionManager.next(state).filter(tarnished -> {
            boolean isPristine = CorrosionManager.isPristine(state.getBlock());
            if (!isPristine && hasPristineAround(pos, level)) return false;

            level.setBlockAndUpdate(pos, tarnished);

            return true;
        }).isPresent();
    }

    public static boolean tryPolishing(BlockPos pos, Level level) {
        if (!level.isLoaded(pos)) return false;

        var state = level.getBlockState(pos);

        return CorrosionManager.previous(state).filter(previous -> {
            level.setBlockAndUpdate(pos, previous);

            return true;
        }).isPresent();
    }

    private static boolean hasPristineAround(BlockPos pos, Level level) {
        for (var dir : Direction.values()) {
            var checkPos = pos.relative(dir);
            var checkState = level.getBlockState(checkPos);
            if (CorrosionManager.isPristine(checkState.getBlock())) {
                return true;
            }
        }
        return false;
    }

}