package net.bexla.orevolution.content.data;

import net.bexla.orevolution.Orevolution;
import net.neoforged.fml.loading.LoadingModList;

public enum ModList {
    VANILLA("minecraft"),
    OREVOLUTION(Orevolution.MODID),

    OREGANIZED("oreganized"),
    OELECTRUM("oreganized_electrum"),
    OARGENTUM("oreganized_argentum"),
    COPPERAGE("copperagebackport"),
    VANILLABACKPORT("vanillabackport"),
    CAVERNSANDCHASMS("caverns_and_chasms"),
    SILVERAGE("thesilverage"),
    PINKY("oooh_pinky"),

    BASICWEAPONS("basicweapons"),
    CREATE("create"),
    SHIELDEXP("shieldexp"),
    SPEARS("spears"),
    FARMERSDELIGHT("farmersdelight"),
    CLUTTERNOMORE("clutternomore"),

    ;

    private final String id;

    ModList(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public boolean isLoaded() {
        if(net.neoforged.fml.ModList.get() != null)
            return net.neoforged.fml.ModList.get().isLoaded(id);
        return LoadingModList.get().getModFileById(id) != null;
    }
}
