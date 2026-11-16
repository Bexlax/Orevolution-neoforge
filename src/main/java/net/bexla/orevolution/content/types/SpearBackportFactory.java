package net.bexla.orevolution.content.types;

import net.bexla.orevolution.content.types.item.SpearItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

public class SpearBackportFactory {
    public static Item create(Tier tier, float[] stats) {
        return new SpearItem(
                tier,
                new SpearItem.SpearStats(
                        stats[0], stats[1], stats[2],
                        stats[3], stats[4], stats[5],
                        stats[6], stats[7], stats[8]
                ),
                new Item.Properties()
        );
    }
}