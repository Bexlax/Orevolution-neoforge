package net.bexla.orevolution.content.types;

import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

public class VanillaBackportFactory {
    public static Item create(Tier tier, float[] stats) {
        return new SpearItem(
                tier,
                stats[0], stats[1], stats[2],
                stats[3], stats[4], stats[5],
                stats[6], stats[7], stats[8],
                new Item.Properties()
        );
    }
}