package net.bexla.orevolution.events;

import net.bexla.orevolution.content.types.CorrosionManager;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.Arrays;

public class TungstenCorrodeSubscriber {
    // taken from Oreganized (Argentum Module by Team Galena)
    // https://github.com/TeamGalena/oreganized/blob/main/1.21.x/modules/argentum/src/main/java/galena/oreganized/argentum/event/TarnishEvents.java
    // i'll be modifying this soon
    private static void corrodeArea(Level level, BlockPos center, RandomSource random) {
        int radius = 3;
        int maxIter = 10;
        int maxConversions = 4;

        var mutable = center.mutable();

        for (int x = 0; x < 2; x++)
            for (int y = 0; y < 2; y++)
                for (int z = 0; z < 2; z++) {
                    mutable.set(x, y, z);
                    CorrosionManager.tryCorrosion(mutable, level);
                }

        for (int i = 0, conversions = 0; i < maxIter && conversions < maxConversions; i++) {
            var directionA = Direction.getRandom(random);
            var directionB = Util.getRandom(Arrays.stream(Direction.values()).filter(it -> it.getAxis() != directionA.getAxis()).toList(), random);

            var pos = center
                    .relative(directionA, random.nextIntBetweenInclusive(2, radius))
                    .relative(directionB, random.nextIntBetweenInclusive(0, radius));

            if (CorrosionManager.tryCorrosion(pos, level)) {
                conversions++;
            }
        }
    }
}
