package net.bexla.orevolution.mixins.compat;

import com.khazoda.basicweapons.registry.WeaponRegistry;
import com.khazoda.basicweapons.registry.WeaponRegistry.*;
import net.bexla.orevolution.content.data.OrevolutionTiers;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(WeaponRegistry.class)
public abstract class WeaponRegistryMixin {

    @Shadow
    @Final
    @Mutable
    public static List<MaterialEntry> VANILLA_MATERIALS;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void addOrevolutionMaterials(CallbackInfo ci) {
        List<MaterialEntry> materials = new ArrayList<>(VANILLA_MATERIALS);

        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.TIN, "tin"));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.CASSITERITE, "cassiterite"));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.PLATINUM, "platinum"));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.MOONSTONE, "moonstone"));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.TUNGSTEN, "tungsten",
                Item.Properties::fireResistant));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.AETHERSTEEL, "aethersteel",
                Item.Properties::fireResistant));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.STEEL, "steel"));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.LIVINGSTONE, "livingstone"));
        materials.add(new MaterialEntry(OrevolutionTiers.ToolTiers.VERDITE, "verdite"));

        VANILLA_MATERIALS = materials;
    }
}