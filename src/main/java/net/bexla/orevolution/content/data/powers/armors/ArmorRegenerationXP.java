package net.bexla.orevolution.content.data.powers.armors;

import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.types.power.armor.ArmorPowerMobEffects;
import net.bexla.orevolution.content.types.power.armor.OrevolutionArmorPower;
import org.jetbrains.annotations.NotNull;

public class ArmorRegenerationXP extends OrevolutionArmorPower {

    public ArmorRegenerationXP(String tooltipId, @NotNull IConditional conditional) {
        super(tooltipId, conditional);
    }


}
