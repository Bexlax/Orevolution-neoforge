package net.bexla.orevolution.content.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;

public record Corrode(Block nextStage) {
    public static final Codec<Corrode> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    BuiltInRegistries.BLOCK.byNameCodec().fieldOf("next_stage").forGetter(Corrode::nextStage)
            ).apply(instance, Corrode::new)
    );

}