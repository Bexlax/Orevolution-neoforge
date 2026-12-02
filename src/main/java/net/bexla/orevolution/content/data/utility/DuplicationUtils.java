package net.bexla.orevolution.content.data.utility;

import dev.tazer.clutternomore.shape.ShapeMap;
import net.bexla.orevolution.content.data.ModList;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.List;

public class DuplicationUtils {
    public enum Type {
        NEVER, UNCOMMON,
        RARE, DOUBLE,
        ORES
    }

    public static boolean hasDuplicationType(Type type, BlockState state) {
        TagKey<Block> key = null;

        switch (type) {
            case NEVER -> key = OrevolutionTags.Blocks.NEVER_DUPLICATE_CHANCE;
            case UNCOMMON -> key = OrevolutionTags.Blocks.UNCOMMON_DUPLICATE_CHANCE;
            case RARE -> key = OrevolutionTags.Blocks.RARE_DUPLICATE_CHANCE;
            case DOUBLE -> key = OrevolutionTags.Blocks.DOUBLE_DUPLICATE_CHANCE;
            case ORES -> key = Tags.Blocks.ORES;
        }

        if (!ModList.CLUTTERNOMORE.isLoaded())
            return state.is(key);
        return parentHasTag(state, key);
    }

    public static boolean parentHasTag(BlockState state, TagKey<Block> tag) {
        return Block.byItem(ShapeMap.getParent(state.getBlock().asItem())).defaultBlockState().is(tag);
    }

    public static void addDrops(Level level, List<ItemEntity> drops, double chance, int extraDrops) {
        if (Math.random() < chance && extraDrops > 0) {
            List<ItemEntity> additionalDrops = new ArrayList<>();

            for (ItemEntity drop : drops) {
                for (int i = 0; i < extraDrops; i++) {
                    ItemEntity duplicate = new ItemEntity(level, drop.getX(), drop.getY(), drop.getZ(), drop.getItem().copy());
                    additionalDrops.add(duplicate);
                }
            }

            drops.addAll(additionalDrops);
        }
    }
}