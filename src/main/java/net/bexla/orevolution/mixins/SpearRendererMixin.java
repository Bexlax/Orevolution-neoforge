package net.bexla.orevolution.mixins;

import com.blackgear.vanillabackport.client.level.renderer.item.SpearRenderer;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.bexla.orevolution.init.modcompat.BackportRegistry;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashSet;
import java.util.Set;

@Mixin(targets = "com.blackgear.vanillabackport.client.level.renderer.item.SpearRenderer", remap = false)
public class SpearRendererMixin {
    @Shadow
    @Final
    @Mutable
    public static Set<ItemLike> SPEARS;

    @Inject(method = "<clinit>", at = @At(value = "INVOKE",
                    target = "Lcom/blackgear/vanillabackport/client/level/renderer/item/SpearRenderer;buildModels()Ljava/util/Map;",
            remap = false),
            remap = false)
    private static void orevolution$addSpears(CallbackInfo ci) {
        Set<ItemLike> spears = new HashSet<>(SPEARS);

        spears.addAll(Set.of(
                BackportRegistry.TIN_SPEAR.get(),
                BackportRegistry.AETHERSTEEL_SPEAR.get(),
                BackportRegistry.CASSITERITE_SPEAR.get(),
                BackportRegistry.LIVINGSTONE_SPEAR.get(),
                BackportRegistry.PLATINUM_SPEAR.get(),
                BackportRegistry.MOONSTONE_SPEAR.get(),
                BackportRegistry.VERDITE_SPEAR.get(),
                BackportRegistry.TUNGSTEN_SPEAR.get()
        ));

        SPEARS = Set.copyOf(spears);
    }

    @Inject(method = "create", at = @At("HEAD"), cancellable = true, remap = false)
    private static void orevolution$useItemNamespace(Item item, CallbackInfoReturnable<ModelResourceLocation> cir) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);

        cir.setReturnValue(new ModelResourceLocation(itemId.withSuffix("_in_hand"), "inventory"));
    }
}
