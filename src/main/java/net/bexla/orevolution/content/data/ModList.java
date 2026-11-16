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

    CREATE("create"),
    SHIELDEXP("shieldexp"),
    SPEARS("spears"),
    FARMERSDELIGHT("farmersdelight"),

    ;

    private final String id;

    ModList(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public boolean isLoaded() {
        return LoadingModList.get().getModFileById(id) != null;
    }
}
