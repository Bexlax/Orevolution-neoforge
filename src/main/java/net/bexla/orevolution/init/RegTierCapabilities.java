package net.bexla.orevolution.init;

import com.blackgear.vanillabackport.common.registries.items.ModToolMaterials;
import com.github.smallinger.copperagebackport.item.armor.CopperArmorMaterial;
import com.github.smallinger.copperagebackport.item.tools.CopperTier;
import com.jerrylu086.oooh_pinky.OoohPinky;
import com.jerrylu086.oooh_pinky.items.tiers.ModItemTier;
import com.mojang.logging.LogUtils;
import com.phantomwing.thesilverage.armor.ModArmorMaterials;
import com.phantomwing.thesilverage.tool.ModTiers;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers;
import com.teamabnormals.caverns_and_chasms.core.registry.CCAttributes;
import galena.oreganized.argentum.index.ArgentumAttributes;
import galena.oreganized.argentum.index.ArgentumItems;
import galena.oreganized.electrum.index.ElectrumItems;
import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.data.ModList;
import net.bexla.orevolution.content.data.OrevolutionTiers;
import net.bexla.orevolution.content.data.TierGroups;
import net.bexla.orevolution.content.data.powers.armors.*;
import net.bexla.orevolution.content.data.powers.tools.*;
import net.bexla.orevolution.content.data.utility.Operator;
import net.bexla.orevolution.content.data.utility.OrevolutionTags;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.bexla.orevolution.content.interfaces.IArmorPower;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.interfaces.IToolPower;
import net.bexla.orevolution.content.types.ArmorPowerRegistry;
import net.bexla.orevolution.content.types.ItemPowerRegistry;
import net.bexla.orevolution.content.types.TierModifiers;
import net.bexla.orevolution.content.types.power.armor.OrevolutionArmorPower;
import net.bexla.orevolution.content.types.power.tool.OrevolutionToolPower;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Tiers;

import java.util.ArrayList;
import java.util.List;

import static net.bexla.orevolution.Orevolution.lc;

public class RegTierCapabilities {
    public static final List<Holder<MobEffect>> PLATINUM_TOOL_EFFECTS = List.of(
            RegMobEffects.PURIFICATION, MobEffects.WEAKNESS
    );

    public static final List<Holder<MobEffect>> TIN_ARMOR_IMMUNITY_EFFECTS = List.of(
            MobEffects.POISON, MobEffects.HUNGER
    );

    public static void registerArmorPowers() {
        TierModifiers.getMaterialFromGroup(TierGroups.TIN).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.tinArmorPowers, d,
                        new ArmorGrantImmunityEffects("armor_immunity", IConditional.always(), TIN_ARMOR_IMMUNITY_EFFECTS)
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.CASSITERITE).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.cassiteriteArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorGrantImmunityEffects("armor_immunity", IConditional.always(), TIN_ARMOR_IMMUNITY_EFFECTS),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.ARMOR,
                                        lc("cassiterite_armor_orevolution"),
                                        OrevolutionConfig.POWERS.cassiteriteArmorAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.GOLD).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.goldArmorPowers, d,
                        new ArmorReduceDamageType("gold_armor", IConditional.always(), DamageTypeTags.BYPASSES_ARMOR, OrevolutionConfig.POWERS.goldResidualDamage.get())
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.TUNGSTEN).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.tungstenArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorReduceDamageType("gold_armor", IConditional.always(), DamageTypeTags.BYPASSES_ARMOR, OrevolutionConfig.POWERS.tungstenResidualDamage.get()),
                                new ArmorGrantEffects("armor_wearer_grants", IConditional.always(), OrevolutionConfig.POWERS.tungstenFireResTime.get(), OrevolutionConfig.POWERS.tungstenFireResAmplifier.get(), MobEffects.FIRE_RESISTANCE)
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.BRONZE).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.bronzeArmorPowers, d,
                        new ArmorGrantImmunityEffects("armor_immunity.all_harmful", IConditional.always(), MobEffectCategory.HARMFUL)
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.BRONZE).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.bronzeArmorPowers, d,
                        new ArmorGrantImmunityEffects("armor_immunity.all_harmful", IConditional.always(), MobEffectCategory.HARMFUL)
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.DIVING_BRONZE).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.divingBronzeArmorPowers, d,
                        new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                Attributes.OXYGEN_BONUS,
                                lc("bronze_oxygen_bonus_orevolution"),
                                OrevolutionConfig.POWERS.divingBronzeExtraOxygenAttribute.get(),
                                AttributeModifier.Operation.ADD_VALUE
                        )
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.IRON).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.ironArmorPowers, d,
                        new ArmorReduceDamageType("iron_armor", IConditional.byChance(OrevolutionConfig.POWERS.ironIgnoreChance.get()),
                                DamageTypeTags.IS_PROJECTILE, 0)
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.PLATINUM).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.platinumArmorPowers, d,
                        new ArmorCauseEffectsOnAttacked("", "armor_wearer_on_attacked_wearer", IConditional.always(),
                                OrevolutionConfig.POWERS.platinumBaseStrenghtTime.get(), OrevolutionConfig.POWERS.platinumStrenghtAmplifier.get(), MobEffects.DAMAGE_BOOST, null)
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.MOONSTONE).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.moonstoneArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorCauseEffectsOnAttacked("", "armor_wearer_on_attacked_wearer", IConditional.always(),
                                        OrevolutionConfig.POWERS.moonstoneBaseStrenghtTime.get(), OrevolutionConfig.POWERS.moonstoneStrenghtAmplifier.get(), MobEffects.DAMAGE_BOOST, null),
                                new ArmorGrantEffects("armor_wearer_grants", IConditional.always(),
                                        80, OrevolutionConfig.POWERS.moonstoneQuicknessAmplifier.get(), RegMobEffects.QUICKNESS)
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.DIAMOND).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.diamondArmorPowers, d,
                        new ArmorReduceDamageType("diamond_armor", IConditional.always(), OrevolutionTags.Misc.IS_KINETIC, OrevolutionConfig.POWERS.diamondResidualDamage.get())
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.NETHERITE).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.netheriteArmorPowers, d,
                        new ArmorReduceDamageType("diamond_armor", IConditional.always(), OrevolutionTags.Misc.IS_KINETIC, OrevolutionConfig.POWERS.netheriteResidualDamage.get())
                )
        );

        IArmorPower aethersteel = new OrevolutionArmorPower("aethersteel", IConditional.always()); // Power is handled in net.bexla.orevolution.events.MiscSubscriber
        List<IArmorPower> aethersteelPowers = new ArrayList<>(List.of(
                new ArmorReduceDamageType("diamond_armor", IConditional.always(), OrevolutionTags.Misc.IS_KINETIC, OrevolutionConfig.POWERS.aethersteelResidualDamage.get()),
                new ArmorGrantEffects("armor_wearer_grants", IConditional.always(), 80, OrevolutionConfig.POWERS.aethersteelHealthBoostAmplifier.get(), MobEffects.HEALTH_BOOST),
                aethersteel
        ));

        aethersteelPowers.removeIf(d -> d.equals(aethersteel) && !OrevolutionConfig.POWERS.aethersteelKeepOnDeath.get());

        TierModifiers.getMaterialFromGroup(TierGroups.AETHERSTEEL).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.POWERS.aethersteelArmorPowers, d,
                        new ArmorMultiPower(aethersteelPowers)
                )
        );

        ArmorPowerRegistry.register(OrevolutionConfig.POWERS.livingstoneArmorPowers, OrevolutionTiers.ArmorMaterials.LIVINGSTONE,
                new ArmorMultiPower(List.of(
                        new ArmorRestauration("regenerates_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.livingstoneArmorDuraRegenPerTick.get(), OrevolutionConfig.POWERS.livingstoneArmorDuraRegenCooldown.get()),
                        new ArmorGrantEffects("armor_wearer_grants_daylight", IConditional.isReceivingDayLight(),
                                60, OrevolutionConfig.POWERS.livingstoneRegenerationAmplifier.get(), MobEffects.REGENERATION)
                ))
        );
        ArmorPowerRegistry.register(OrevolutionConfig.POWERS.verditeArmorPowers, OrevolutionTiers.ArmorMaterials.VERDITE,
                new ArmorMultiPower(List.of(
                        new ArmorRestauration("regenerates_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.verditeDuraRegenPerTick.get(), OrevolutionConfig.POWERS.verditeDuraRegenCooldown.get()),
                        new ArmorGrantEffects("armor_wearer_grants_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.verditeRegenerationTime.get(), OrevolutionConfig.POWERS.verditeRegenerationAmplifier.get(), MobEffects.REGENERATION)
                ))
        );


        TierModifiers.getMaterialFromGroup(TierGroups.ELECTRUM).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.electrumArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.MOVEMENT_SPEED,
                                        lc("electrum_speed_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.electrumMovementSpeedAttribute.get(),
                                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                                ),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.STEP_HEIGHT,
                                        lc("electrum_step_height_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.electrumStepHeightAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.SILVER).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.silverArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        ModList.OREGANIZED.isLoaded()? ArgentumAttributes.INVINCIBILITY_FRAMES : Attributes.ENTITY_INTERACTION_RANGE,
                                        lc("silver_" + (ModList.OREGANIZED.isLoaded()? "invincibility" : "entity_interaction_range") + "_orevolution"),
                                        ModList.OREGANIZED.isLoaded()? OrevolutionConfig.MODCOMPAT.silverInvincibilityFramesAttribute.get() : OrevolutionConfig.MODCOMPAT.silverEntityInteractionRangeAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                ),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.SWEEPING_DAMAGE_RATIO,
                                        lc("electrum_sweep_damage_ratio_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.silverSweepingDamageRatioPercentAttribute.get(),
                                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.COPPER).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.copperArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorExtendPickUp("armor_extended_pickup", IConditional.always(),
                                        OrevolutionConfig.MODCOMPAT.copperExtendPickupRangeAttribute.get()),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.BLOCK_INTERACTION_RANGE,
                                        lc("copper_reach_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.copperBlockInteractionRangeAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.EXPOSED_COPPER).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.exposedCopperArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorExtendPickUp("armor_extended_pickup", IConditional.always(),
                                        OrevolutionConfig.MODCOMPAT.exposedCopperExtendPickupRangeAttribute.get()),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.BLOCK_INTERACTION_RANGE,
                                        lc("oxidizing_copper_reach_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.exposedCopperBlockInteractionRangeAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.WEATHERED_COPPER).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.weatheredCopperArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorExtendPickUp("armor_extended_pickup", IConditional.always(),
                                        OrevolutionConfig.MODCOMPAT.weatheredCopperExtendPickupRangeAttribute.get()),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.BLOCK_INTERACTION_RANGE,
                                        lc("oxidizing_copper_reach_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.weatheredCopperBlockInteractionRangeAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.OXIDIZED_COPPER).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.oxidizedCopperArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorExtendPickUp("armor_extended_pickup", IConditional.always(),
                                        OrevolutionConfig.MODCOMPAT.oxidizedCopperExtendPickupRangeAttribute.get()),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.BLOCK_INTERACTION_RANGE,
                                        lc("oxidizing_copper_reach_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.oxidizedCopperBlockInteractionRangeAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        TierModifiers.getMaterialFromGroup(TierGroups.ROSE_GOLD).forEach(d ->
                ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.roseGoldArmorPowers, d,
                        new ArmorMultiPower(List.of(
                                new ArmorExtendPickUp("armor_extended_pickup", IConditional.always(),
                                        OrevolutionConfig.MODCOMPAT.roseGoldExtendPickupRangeAttribute.get()),
                                new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                        Attributes.BLOCK_INTERACTION_RANGE,
                                        lc("rose_gold_reach_orevolution"),
                                        OrevolutionConfig.MODCOMPAT.roseGoldBlockInteractionRangeAttribute.get(),
                                        AttributeModifier.Operation.ADD_VALUE
                                )
                        ))
                )
        );

        if(ModList.CAVERNSANDCHASMS.isLoaded()) {
            ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.necromiumArmorPowers, CCTiers.CCArmorMaterials.NECROMIUM,
                    new ArmorMultiPower(List.of(
                            new ArmorPreventDeath("prevent_death", IConditional.always(), OrevolutionConfig.MODCOMPAT.necromiumSacrificeTime.get(), OrevolutionConfig.MODCOMPAT.necromiumSacrificeAmplifier.get(), RegMobEffects.SACRIFICE,
                                    OrevolutionConfig.MODCOMPAT.necromiumRecoveredHealth.get().floatValue(), OrevolutionConfig.MODCOMPAT.necromiumInvulnerabilityTime.get(), OrevolutionConfig.MODCOMPAT.necromiumArmorDamagePercent.get()),
                            new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                                    CCAttributes.SLOWNESS_RETRIBUTION,
                                    lc("necromium_slowness_retribution_orevolution"),
                                    OrevolutionConfig.MODCOMPAT.necromiumSlownessRetributionAttribute.get(),
                                    AttributeModifier.Operation.ADD_VALUE
                            )
                    ))
            );

            IArmorPower sanguine = new OrevolutionArmorPower("sanguine", IConditional.always(), new Object[] {OrevolutionConfig.MODCOMPAT.sanguineVisibility.get()}); // vagueposting
            List<IArmorPower> sanguinePowers = new ArrayList<>(List.of(
                    new ArmorGrantEffects("armor_wearer_grants", IConditional.playerHPPercentage(OrevolutionConfig.MODCOMPAT.sanguinePercentage.get().floatValue(), OrevolutionConfig.MODCOMPAT.sanguinePercentageLowerThan.get()),
                            OrevolutionConfig.MODCOMPAT.sanguineResistanceTime.get(), OrevolutionConfig.MODCOMPAT.sanguineResistanceAmplifier.get(), MobEffects.DAMAGE_RESISTANCE),
                    new ArmorModifyAttribute("attribute_increase", IConditional.always(),
                            CCAttributes.LIFESTEAL,
                            lc("sanguine_lifesteal_orevolution"),
                            OrevolutionConfig.MODCOMPAT.sanguineLifestealAttribute.get(),
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    sanguine
            ));

            sanguinePowers.removeIf(d -> d.equals(sanguine) && OrevolutionConfig.MODCOMPAT.sanguineVisibility.get() == 1);

            ArmorPowerRegistry.register(OrevolutionConfig.MODCOMPAT.sanguineArmorPowers, CCTiers.CCArmorMaterials.SANGUINE,
                    new ArmorMultiPower(sanguinePowers)
            );
        }
        
        OrevolutionUtils.debug("Registered armor powers");
    }

    public static void registerToolsPowers() {
        TierModifiers.getTiersFromGroup(TierGroups.TIN).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.tinToolPowers, OrevolutionConfig.POWERS.tinWeaponPowers,
                        new ToolIncreaseDrops("duplication", IConditional.always(),
                                OrevolutionConfig.POWERS.tinDupeDrops.get(), OrevolutionConfig.POWERS.tinDupeChance.get()),
                        new ToolCauseEffectOnHit("on_hit_effect", "", IConditional.byChance(OrevolutionConfig.POWERS.tinPoisonChance.get()),
                                OrevolutionConfig.POWERS.tinPoisonTime.get(), OrevolutionConfig.POWERS.tinPoisonAmplifier.get(), MobEffects.POISON, null)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.CASSITERITE).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.cassiteriteToolPowers, OrevolutionConfig.POWERS.cassiteriteWeaponPowers,
                        new ToolIncreaseDrops("duplication", IConditional.always(),
                                OrevolutionConfig.POWERS.cassiteriteDupeDrops.get(), OrevolutionConfig.POWERS.cassiteriteDupeChance.get()),
                        new ToolCauseEffectOnHit("on_hit_effect", "", IConditional.always(),
                                OrevolutionConfig.POWERS.cassiteritePoisonTime.get(), OrevolutionConfig.POWERS.cassiteritePoisonAmplifier.get(), MobEffects.POISON, null)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.GOLD).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.goldToolPowers, OrevolutionConfig.POWERS.goldWeaponPowers,
                        new ToolAvoidDurabilityLose("avoid_damage", IConditional.byChance(OrevolutionConfig.POWERS.goldDamageChance.get())),
                        new ToolAddXPOnKill("xp_looting", IConditional.always(), OrevolutionConfig.POWERS.goldXPAmount.get())
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.TUNGSTEN).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.goldToolPowers, OrevolutionConfig.POWERS.goldWeaponPowers,
                        new ToolAvoidDurabilityLose("avoid_damage", IConditional.byChance(OrevolutionConfig.POWERS.tungstenDamageChance.get())),
                        new ToolAddXPOnKill("xp_looting", IConditional.always(), OrevolutionConfig.POWERS.tungstenXPAmount.get())
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.IRON).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.ironToolPowers, OrevolutionConfig.POWERS.ironWeaponPowers,
                        new ToolSpeedDurabilityRelative("durability_speed", IConditional.always(),
                                OrevolutionConfig.POWERS.ironMinSpeedMult.get().floatValue(),
                                OrevolutionConfig.POWERS.ironMaxSpeedMult.get().floatValue(),
                                OrevolutionConfig.POWERS.ironExponentSpeedMult.get().floatValue()),
                        new ToolDamageDurabilityRelative("durability_damage", IConditional.always(),
                                OrevolutionConfig.POWERS.ironMinDamageMult.get().floatValue(),
                                OrevolutionConfig.POWERS.ironMaxDamageMult.get().floatValue(),
                                OrevolutionConfig.POWERS.ironExponentDamageMult.get().floatValue())
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.STEEL).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.steelToolPowers, OrevolutionConfig.POWERS.steelWeaponPowers,
                        new ToolExpandHarvestArea("multi_break", IConditional.always(), OrevolutionConfig.POWERS.steelRadius.get(), OrevolutionConfig.POWERS.steelHardnessLeniency.get()),
                        new ToolModifyCritDamage("crit_damage", IConditional.always(), Operator.MULTIPLY_FORMAT_PERCENT,  OrevolutionConfig.POWERS.steelCritMult.get().floatValue())
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.PLATINUM).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.platinumToolPowers, OrevolutionConfig.POWERS.platinumWeaponPowers,
                        new ToolIncreaseXP("xp_increase", IConditional.always(), Operator.MULTIPLY_FORMAT_X, OrevolutionConfig.POWERS.platinumXPMult.get()),
                        new ToolCauseEffectOnHit("on_hit_effect", "", IConditional.targetMobType(EntityTypeTags.UNDEAD, "undead"),
                                OrevolutionConfig.POWERS.platinumForceUndeadEffects.get(),
                                OrevolutionConfig.POWERS.platinumUndeadEffectsTime.get(),
                                OrevolutionConfig.POWERS.platinumUndeadEffectsAmplifier.get(),
                                PLATINUM_TOOL_EFFECTS, null)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.MOONSTONE).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.moonstoneToolPowers, OrevolutionConfig.POWERS.moonstoneWeaponPowers,
                        new ToolIncreaseXP("xp_increase", IConditional.always(), Operator.MULTIPLY_FORMAT_X, OrevolutionConfig.POWERS.moonstoneXPMult.get()),
                        new ToolCauseEffectOnHit("on_hit_effect", "", IConditional.targetIsHostile(),
                                OrevolutionConfig.POWERS.moonstoneForceMonsterEffects.get(),
                                OrevolutionConfig.POWERS.moonstoneMonsterEffectsTime.get(),
                                OrevolutionConfig.POWERS.moonstoneMonsterEffectsAmplifier.get(),
                                PLATINUM_TOOL_EFFECTS, null)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.DIAMOND).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.diamondToolPowers, OrevolutionConfig.POWERS.diamondWeaponPowers,
                        new ToolModifyMiningSpeed("hardness_speed", IConditional.always(),
                                (player, stack, state, s) -> s + state.getBlock().defaultDestroyTime(), "funny value"),
                        new ToolModifyDealtDamage("extra_damage_dealt", IConditional.targetHasArmor(), Operator.ADD, OrevolutionConfig.POWERS.diamondArmoredDamage.get().floatValue())
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.NETHERITE).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.netheriteToolPowers, OrevolutionConfig.POWERS.netheriteWeaponPowers,
                        new ToolAutosmelt("autosmelt", IConditional.oneOf(IConditional.isBlockstateTaggedAs(OrevolutionTags.Blocks.AUTOSMELT))),
                        new ToolModifyDealtDamage("extra_damage_dealt", IConditional.targetHPPercentage(OrevolutionConfig.POWERS.netheritePercentage.get().floatValue(), OrevolutionConfig.POWERS.netheritePercentageLowerThan.get()),
                                Operator.MULTIPLY_FORMAT_PERCENT, OrevolutionConfig.POWERS.netheriteDamageMult.get().floatValue())
                )
        );

        IToolPower aethersteel = new OrevolutionToolPower("aethersteel", IConditional.always()); // Power is handled in net.bexla.orevolution.events.MiscSubscriber
        List<IToolPower> aethersteelToolPowers = new ArrayList<>(List.of(
                new ToolAutosmelt("autosmelt", IConditional.oneOf(IConditional.isBlockstateTaggedAs(OrevolutionTags.Blocks.AUTOSMELT))),
                aethersteel
        ));
        List<IToolPower> aethersteelWeaponPowers = new ArrayList<>(List.of(
                new ToolModifyDealtDamage("extra_damage_dealt", IConditional.targetHPPercentage(OrevolutionConfig.POWERS.aethersteelPercentage.get().floatValue(), OrevolutionConfig.POWERS.aethersteelPercentageLowerThan.get()),
                        Operator.MULTIPLY_FORMAT_PERCENT, OrevolutionConfig.POWERS.aethersteelDamageMult.get().floatValue()),
                aethersteel
        ));

        aethersteelToolPowers.removeIf(d -> d.equals(aethersteel) && !OrevolutionConfig.POWERS.aethersteelKeepOnDeath.get());
        aethersteelWeaponPowers.removeIf(d -> d.equals(aethersteel) && !OrevolutionConfig.POWERS.aethersteelKeepOnDeath.get());

        TierModifiers.getTiersFromGroup(TierGroups.AETHERSTEEL).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.POWERS.aethersteelToolPowers, OrevolutionConfig.POWERS.aethersteelWeaponPowers,
                        new ToolMultiPower(aethersteelToolPowers),
                        new ToolMultiPower(aethersteelWeaponPowers)
                )
        );

        ItemPowerRegistry.register(OrevolutionTiers.ToolTiers.LIVINGSTONE, OrevolutionConfig.POWERS.livingstoneToolPowers, OrevolutionConfig.POWERS.livingstoneWeaponPowers,
                new ToolMultiPower(List.of(
                        new ToolRegenerateDurability("regenerates_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.livingstoneToolDuraRegenPerTick.get(), OrevolutionConfig.POWERS.livingstoneToolDuraRegenCooldown.get()),
                        new ToolCropIncrease("duplication_crops", IConditional.always(),
                                OrevolutionConfig.POWERS.livingstoneCropIncrease.get(), OrevolutionConfig.POWERS.livingstoneCropChance.get())
                )),
                new ToolMultiPower(List.of(
                        new ToolRegenerateDurability("regenerates_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.livingstoneWeaponDuraRegenPerTick.get(), OrevolutionConfig.POWERS.livingstoneWeaponDuraRegenCooldown.get()),
                        new ToolCauseEffectOnHit("on_hit_effect", "", IConditional.byChance(OrevolutionConfig.POWERS.livingstonePetrifiedChance.get()),
                                OrevolutionConfig.POWERS.livingstonePetrifiedTime.get(), OrevolutionConfig.POWERS.livingstonePetrifiedAmplifier.get(), RegMobEffects.PETRIFIED, null)
                ))
        );
        ItemPowerRegistry.register(OrevolutionTiers.ToolTiers.VERDITE, OrevolutionConfig.POWERS.verditeToolPowers, OrevolutionConfig.POWERS.verditeWeaponPowers,
                new ToolMultiPower(List.of(
                        new ToolRegenerateDurability("regenerates_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.verditeToolDuraRegenPerTick.get(), OrevolutionConfig.POWERS.verditeToolDuraRegenCooldown.get()),
                        new ToolCropIncrease("duplication_crops", IConditional.always(),
                                OrevolutionConfig.POWERS.verditeCropIncrease.get(), OrevolutionConfig.POWERS.verditeCropChance.get())
                )),
                new ToolMultiPower(List.of(
                        new ToolRegenerateDurability("regenerates_daylight", IConditional.isReceivingDayLight(),
                                OrevolutionConfig.POWERS.verditeWeaponDuraRegenPerTick.get(), OrevolutionConfig.POWERS.verditeWeaponDuraRegenCooldown.get()),
                        new ToolCauseEffectOnHit("", "attacker_on_hit_effect", IConditional.byChance(OrevolutionConfig.POWERS.verditeSaturationChance.get()),
                                OrevolutionConfig.POWERS.verditeSaturationTime.get(), OrevolutionConfig.POWERS.verditeSaturationAmplifier.get(), null, MobEffects.SATURATION)
                ))
        );

        TierModifiers.getTiersFromGroup(TierGroups.ELECTRUM).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.electrumToolPowers, OrevolutionConfig.MODCOMPAT.electrumWeaponPowers,
                        new ToolAddEffectPerBlockMined("consecutive_blocks_grants", IConditional.always(),
                                MobEffects.DIG_SPEED, OrevolutionConfig.MODCOMPAT.electrumMinBlocksHaste.get(), OrevolutionConfig.MODCOMPAT.electrumHasteTime.get(), OrevolutionConfig.MODCOMPAT.electrumHasteMaxAmplifier.get()),
                        new ToolDamageConsecutiveHits("consecutive_hits_damage", IConditional.always(),
                                OrevolutionConfig.MODCOMPAT.electrumMaxHitsDamage.get(), true)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.SILVER).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.silverToolPowers, OrevolutionConfig.MODCOMPAT.silverWeaponPowers,
                        new ToolSpeedDurabilityRelative("speed_durability", IConditional.always(), true,
                                OrevolutionConfig.MODCOMPAT.silverMinSpeedMult.get().floatValue(),
                                OrevolutionConfig.MODCOMPAT.silverMaxSpeedMult.get().floatValue(),
                                OrevolutionConfig.MODCOMPAT.silverExponentSpeedMult.get().floatValue()),
                        new ToolDamageDurabilityRelative("damage_durability", IConditional.always(), true,
                                OrevolutionConfig.MODCOMPAT.silverMinDamageMult.get().floatValue(),
                                OrevolutionConfig.MODCOMPAT.silverMaxDamageMult.get().floatValue(),
                                OrevolutionConfig.MODCOMPAT.silverExponentDamageMult.get().floatValue())
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.COPPER).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.copperToolPowers, OrevolutionConfig.MODCOMPAT.copperWeaponPowers,
                        new ToolAddEffectPerBlockMined("consecutive_blocks_grants", IConditional.always(),
                                MobEffects.DIG_SPEED, OrevolutionConfig.MODCOMPAT.copperMinBlocksHaste.get(), OrevolutionConfig.MODCOMPAT.copperTimeHaste.get(), OrevolutionConfig.MODCOMPAT.copperMaxHasteAmplifier.get()),
                        new ToolDamageConsecutiveHits("consecutive_hits_damage", IConditional.always(),
                                OrevolutionConfig.MODCOMPAT.copperMaxHitsDamage.get(), true)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.EXPOSED_COPPER).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.copperToolPowers, OrevolutionConfig.MODCOMPAT.copperWeaponPowers,
                        new ToolAddEffectPerBlockMined("consecutive_blocks_grants", IConditional.always(),
                                MobEffects.DIG_SPEED, OrevolutionConfig.MODCOMPAT.copperMinBlocksHaste.get(), OrevolutionConfig.MODCOMPAT.copperTimeHaste.get(), OrevolutionConfig.MODCOMPAT.copperMaxHasteAmplifier.get()),
                        new ToolDamageConsecutiveHits("consecutive_hits_damage", IConditional.always(),
                                OrevolutionConfig.MODCOMPAT.copperMaxHitsDamage.get(), true)
                )
        );
        TierModifiers.getTiersFromGroup(TierGroups.WEATHERED_COPPER).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.copperToolPowers, OrevolutionConfig.MODCOMPAT.copperWeaponPowers,
                        new ToolAddEffectPerBlockMined("consecutive_blocks_grants", IConditional.always(),
                                MobEffects.DIG_SPEED, OrevolutionConfig.MODCOMPAT.copperMinBlocksHaste.get(), OrevolutionConfig.MODCOMPAT.copperTimeHaste.get(), OrevolutionConfig.MODCOMPAT.copperMaxHasteAmplifier.get()),
                        new ToolDamageConsecutiveHits("consecutive_hits_damage", IConditional.always(),
                                OrevolutionConfig.MODCOMPAT.copperMaxHitsDamage.get(), true)
                )
        );
        TierModifiers.getTiersFromGroup(TierGroups.OXIDIZED_COPPER).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.copperToolPowers, OrevolutionConfig.MODCOMPAT.copperWeaponPowers,
                        new ToolAddEffectPerBlockMined("consecutive_blocks_grants", IConditional.always(),
                                MobEffects.DIG_SPEED, OrevolutionConfig.MODCOMPAT.copperMinBlocksHaste.get(), OrevolutionConfig.MODCOMPAT.copperTimeHaste.get(), OrevolutionConfig.MODCOMPAT.copperMaxHasteAmplifier.get()),
                        new ToolDamageConsecutiveHits("consecutive_hits_damage", IConditional.always(),
                                OrevolutionConfig.MODCOMPAT.copperMaxHitsDamage.get(), true)
                )
        );

        TierModifiers.getTiersFromGroup(TierGroups.ROSE_GOLD).forEach(d ->
                ItemPowerRegistry.register(d, OrevolutionConfig.MODCOMPAT.roseGoldToolPowers, OrevolutionConfig.MODCOMPAT.roseGoldArmorPowers,
                        new ToolModifyMiningSpeed("experience_speed", IConditional.always(),
                                (player, stack, state, s)
                                        -> s + (Math.min(player.experienceLevel, OrevolutionConfig.MODCOMPAT.roseGoldMaxSpeedXPLevel.get()) * OrevolutionConfig.MODCOMPAT.roseGoldSpeedXPLevelMultiplier.get().floatValue()),
                                OrevolutionConfig.MODCOMPAT.roseGoldMaxSpeedXPLevel.get()),
                        new ToolModifyDealtDamage("experience_damage", IConditional.always(),
                                (stack, target, attacker, source, s) -> {
                                    if(!(attacker instanceof Player player)) return s;
                                    return s + (Math.min(player.experienceLevel, OrevolutionConfig.MODCOMPAT.roseGoldMaxDamageXPLevel.get()) * OrevolutionConfig.MODCOMPAT.roseGoldDamageXPLevelMultiplier.get().floatValue());
                                }, OrevolutionConfig.MODCOMPAT.roseGoldMaxDamageXPLevel.get())
                )
        );

        if(ModList.CAVERNSANDCHASMS.isLoaded()) {
            ItemPowerRegistry.register(CCTiers.CCItemTiers.NECROMIUM, OrevolutionConfig.MODCOMPAT.necromiumToolPowers, OrevolutionConfig.MODCOMPAT.necromiumArmorPowers,
                    new ToolModifyMiningSpeed("experience_speed", IConditional.always(),
                            (player, stack, state, s)
                                    -> s + (Math.min(player.experienceLevel, OrevolutionConfig.MODCOMPAT.necromiumMaxSpeedXPLevel.get()) * OrevolutionConfig.MODCOMPAT.necromiumSpeedXPLevelMultiplier.get().floatValue()),
                            OrevolutionConfig.MODCOMPAT.necromiumMaxSpeedXPLevel.get()),
                    new ToolModifyDealtDamage("experience_damage", IConditional.always(),
                            (stack, target, attacker, source, s) -> {
                                if(!(attacker instanceof Player player)) return s;
                                return s + (Math.min(player.experienceLevel, OrevolutionConfig.MODCOMPAT.necromiumMaxDamageXPLevel.get()) * OrevolutionConfig.MODCOMPAT.necromiumDamageXPLevelMultiplier.get().floatValue());
                            }, OrevolutionConfig.MODCOMPAT.necromiumMaxDamageXPLevel.get())
            );
        }

        OrevolutionUtils.debug("Registered tool powers");
    }

    public static void registerTierModifier() {
        TierModifiers.registerDefaults(Tiers.WOOD, null,
                TierGroups.WOOD,
                OrevolutionConfig.TOOLSTATS.woodMaxUses,
                OrevolutionConfig.TOOLSTATS.woodHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.woodTieredItems);

        TierModifiers.registerDefaults(Tiers.STONE, null,
                TierGroups.STONE,
                OrevolutionConfig.TOOLSTATS.stoneMaxUses,
                OrevolutionConfig.TOOLSTATS.stoneHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.stoneTieredItems);

        TierModifiers.registerDefaults(Tiers.IRON, ArmorMaterials.IRON,
                TierGroups.IRON,
                OrevolutionConfig.TOOLSTATS.ironMaxUses,
                OrevolutionConfig.TOOLSTATS.ironHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.ironTieredItems);

        TierModifiers.registerDefaults(Tiers.GOLD, ArmorMaterials.GOLD,
                TierGroups.GOLD,
                OrevolutionConfig.TOOLSTATS.goldMaxUses,
                OrevolutionConfig.TOOLSTATS.goldHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.goldTieredItems);

        TierModifiers.registerDefaults(Tiers.DIAMOND, ArmorMaterials.DIAMOND,
                TierGroups.DIAMOND,
                OrevolutionConfig.TOOLSTATS.diamondMaxUses,
                OrevolutionConfig.TOOLSTATS.diamondHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.diamondTieredItems);

        TierModifiers.registerDefaults(Tiers.NETHERITE, ArmorMaterials.NETHERITE,
                TierGroups.NETHERITE,
                OrevolutionConfig.TOOLSTATS.netheriteMaxUses,
                OrevolutionConfig.TOOLSTATS.netheriteHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.netheriteTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.TIN, OrevolutionTiers.ArmorMaterials.TIN,
                TierGroups.TIN,
                OrevolutionConfig.TOOLSTATS.tinMaxUses,
                OrevolutionConfig.TOOLSTATS.tinHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.tinTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.CASSITERITE, OrevolutionTiers.ArmorMaterials.CASSITERITE,
                TierGroups.CASSITERITE,
                OrevolutionConfig.TOOLSTATS.cassiteriteMaxUses,
                OrevolutionConfig.TOOLSTATS.cassiteriteHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.cassiteriteTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.PLATINUM, OrevolutionTiers.ArmorMaterials.PLATINUM,
                TierGroups.PLATINUM,
                OrevolutionConfig.TOOLSTATS.platinumMaxUses,
                OrevolutionConfig.TOOLSTATS.platinumHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.platinumTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.MOONSTONE, OrevolutionTiers.ArmorMaterials.MOONSTONE,
                TierGroups.MOONSTONE,
                OrevolutionConfig.TOOLSTATS.moonstoneMaxUses,
                OrevolutionConfig.TOOLSTATS.moonstoneHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.platinumTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.STEEL, OrevolutionTiers.ArmorMaterials.STEEL,
                TierGroups.STEEL,
                OrevolutionConfig.TOOLSTATS.steelMaxUses,
                OrevolutionConfig.TOOLSTATS.steelHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.steelTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.TUNGSTEN, OrevolutionTiers.ArmorMaterials.TUNGSTEN,
                TierGroups.TUNGSTEN,
                OrevolutionConfig.TOOLSTATS.tungstenMaxUses,
                OrevolutionConfig.TOOLSTATS.tungstenHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.tungstenTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.AETHERSTEEL, OrevolutionTiers.ArmorMaterials.AETHERSTEEL,
                TierGroups.AETHERSTEEL,
                OrevolutionConfig.TOOLSTATS.aethersteelMaxUses,
                OrevolutionConfig.TOOLSTATS.aethersteelHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.aethersteelTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.LIVINGSTONE,
                OrevolutionConfig.TOOLSTATS.livingstoneMaxUses,
                OrevolutionConfig.TOOLSTATS.livingstoneHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.livingstoneTieredItems);

        TierModifiers.registerDefaults(OrevolutionTiers.ToolTiers.VERDITE,
                OrevolutionConfig.TOOLSTATS.verditeMaxUses,
                OrevolutionConfig.TOOLSTATS.verditeHarvestRestrictions,
                OrevolutionConfig.TOOLSTATS.verditeTieredItems);

        if(ModList.OELECTRUM.isLoaded()) {
            TierModifiers.registerDefaults(ElectrumItems.ELECTRUM_TIER, ElectrumItems.ELECTRUM_MATERIAL,
                    TierGroups.ELECTRUM,
                    OrevolutionConfig.MODCOMPAT.electrumMaxUses,
                    OrevolutionConfig.MODCOMPAT.electrumHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.electrumTieredItems);
        }

        if(ModList.OARGENTUM.isLoaded()) {
            TierModifiers.registerDefaults(ArgentumItems.SILVER_TIER, ArgentumItems.SILVER_MATERIAL,
                    TierGroups.SILVER,
                    OrevolutionConfig.MODCOMPAT.silverMaxUses,
                    OrevolutionConfig.MODCOMPAT.silverHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.silverTieredItems);
        }

        if(ModList.SILVERAGE.isLoaded()) {
            TierModifiers.registerDefaults(ModTiers.SILVER, ModArmorMaterials.SILVER_ARMOR_MATERIAL,
                    TierGroups.SILVER,
                    OrevolutionConfig.MODCOMPAT.silverMaxUses,
                    OrevolutionConfig.MODCOMPAT.silverHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.silverTieredItems);
        }

        if(ModList.CAVERNSANDCHASMS.isLoaded()) {
            TierModifiers.registerDefaults(CCTiers.CCItemTiers.SILVER, CCTiers.CCArmorMaterials.SILVER,
                    TierGroups.SILVER,
                    OrevolutionConfig.MODCOMPAT.silverMaxUses,
                    OrevolutionConfig.MODCOMPAT.silverHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.silverTieredItems);

            TierModifiers.registerDefaults(CCTiers.CCItemTiers.COPPER, CCTiers.CCArmorMaterials.COPPER,
                    TierGroups.COPPER,
                    OrevolutionConfig.MODCOMPAT.copperMaxUsesCC,
                    OrevolutionConfig.MODCOMPAT.copperHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.copperTieredItems);

            TierModifiers.registerGroupID(TierGroups.EXPOSED_COPPER, CCTiers.CCArmorMaterials.EXPOSED_COPPER);
            TierModifiers.registerGroupID(TierGroups.WEATHERED_COPPER, CCTiers.CCArmorMaterials.WEATHERED_COPPER);
            TierModifiers.registerGroupID(TierGroups.OXIDIZED_COPPER, CCTiers.CCArmorMaterials.OXIDIZED_COPPER);

            TierModifiers.registerDefaults(CCTiers.CCItemTiers.NECROMIUM,
                    OrevolutionConfig.MODCOMPAT.necromiumMaxUses,
                    OrevolutionConfig.MODCOMPAT.necromiumHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.necromiumTieredItems);
        }

        if(ModList.COPPERAGE.isLoaded()) {
            TierModifiers.registerDefaults(CopperTier.INSTANCE, CopperArmorMaterial.COPPER.get(),
                    TierGroups.COPPER,
                    OrevolutionConfig.MODCOMPAT.copperMaxUses,
                    OrevolutionConfig.MODCOMPAT.copperHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.copperTieredItems);
        }

        if(ModList.VANILLABACKPORT.isLoaded()) {
            TierModifiers.registerDefaults(ModToolMaterials.COPPER, com.blackgear.vanillabackport.common.registries.items.ModArmorMaterials.COPPER,
                    TierGroups.COPPER,
                    OrevolutionConfig.MODCOMPAT.copperMaxUses,
                    OrevolutionConfig.MODCOMPAT.copperHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.copperTieredItems);
        }

        if(ModList.PINKY.isLoaded()) {
            TierModifiers.registerDefaults(ModItemTier.ROSE_GOLD, com.jerrylu086.oooh_pinky.registry.ModArmorMaterials.ROSE_GOLD,
                    TierGroups.ROSE_GOLD,
                    OrevolutionConfig.MODCOMPAT.copperMaxUses,
                    OrevolutionConfig.MODCOMPAT.copperHarvestRestrictions,
                    OrevolutionConfig.MODCOMPAT.copperTieredItems);
        }

        OrevolutionUtils.debug("Registered tool stat modifiers");
    }

    public static void registerTierCapabilities() {
        RegTierCapabilities.registerTierModifier();
        registerArmorPowers();
        registerToolsPowers();
    }
}