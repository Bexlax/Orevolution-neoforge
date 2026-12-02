package net.bexla.orevolution.datagen;

import net.bexla.orevolution.Orevolution;
import net.bexla.orevolution.init.RegBlocks;
import net.bexla.orevolution.init.RegItems;
import net.bexla.orevolution.init.RegMobEffects;
import net.bexla.orevolution.init.modcompat.FDRegistry;
import net.bexla.orevolution.init.modcompat.BackportRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Supplier;

public class GENLangENUS extends LanguageProvider {
    public GENLangENUS(PackOutput output) {
        super(output, Orevolution.MODID, "en_us");
    }

    public void addAdvTitle(String advancementTitle, String name) {
        add("advancements.orevolution." + advancementTitle + ".title", name);
    }

    public void addAdvDesc(String advancementTitle, String name) {
        add("advancements.orevolution." + advancementTitle + ".description", name);
    }

    public void addCondition(String tooltipID, String name) {
        add("condition.orevolution." + tooltipID, "(" + name + ")");
    }

    public void addPower(String tooltipID, String name) {
        add("power.orevolution." + tooltipID, name);
    }

    public void colors(String id, String name) {
        add("item.orevolution." + id, name);
        for(DyeColor color : DyeColor.values()) {
            add("item.orevolution." + id + "." + color.getName(), StringUtils.capitalize(color.getName()) + " " + name);
        }
    }

    public void addSmithingTemplateTips(Supplier<Item> item, String nameID, String name, String appliesTo, String ingredients, String baseSlotDescription, String additionsSlotDescription) {
        add("upgrade.orevolution." + nameID + "_upgrade", name);
        addItem(item, "Smithing Template");
        add("item.orevolution.smithing_template." + nameID + "_upgrade.applies_to", appliesTo);
        add("item.orevolution.smithing_template." + nameID + "_upgrade.ingredients", ingredients);
        add("item.orevolution.smithing_template." + nameID + "_upgrade.base_slot_description", baseSlotDescription);
        add("item.orevolution.smithing_template." + nameID + "_upgrade.additions_slot_description", additionsSlotDescription);
    }

    public void addEffect(Supplier<? extends MobEffect> key, String potionkey, String name) {
        add(key.get(), name);
        addPotions(potionkey, name);
    }

    public void addPotions(String key, String name) {
        add("item.minecraft.potion.effect." + key, "Potion of " + name);
        add("item.minecraft.splash_potion.effect." + key, "Splash Potion of " + name);
        add("item.minecraft.lingering_potion.effect." + key, "Lingering Potion of " + name);

        add("item.minecraft.potion.effect." + key + "_long", "Potion of " + name);
        add("item.minecraft.splash_potion.effect." + key + "_long", "Splash Potion of " + name);
        add("item.minecraft.lingering_potion.effect." + key + "_long", "Lingering Potion of " + name);

        add("item.minecraft.potion.effect." + key + "_strong", "Potion of " + name);
        add("item.minecraft.splash_potion.effect." + key + "_strong", "Splash Potion of " + name);
        add("item.minecraft.lingering_potion.effect." + key + "_strong", "Lingering Potion of " + name);

        add("item.minecraft.tipped_arrow.effect." + key, "Arrow of " + name);
        add("item.minecraft.tipped_arrow.effect." + key + "_strong", "Arrow of " + name);
        add("item.minecraft.tipped_arrow.effect." + key + "_long", "Arrow of " + name);
    }

    public void basicWeapon(String tier) {
        for(String type : new String[] {"club", "dagger", "glaive", "hammer", "quarterstaff", "spear"}) {
            add("item.basicweapons." + tier + "_" + type, tier.substring(0, 1).toUpperCase() + tier.substring(1) + " " + type.substring(0, 1).toUpperCase() + type.substring(1));
        }
    }

    @Override
    protected void addTranslations() {
        basicWeapon("tin");
        basicWeapon("platinum");
        basicWeapon("tungsten");
        basicWeapon("cassiterite");
        basicWeapon("moonstone");
        basicWeapon("aethersteel");
        basicWeapon("steel");
        basicWeapon("livingstone");
        basicWeapon("verdite");

        add("orevolution.configuration.gameplay", "Gameplay options");
        add("orevolution.configuration.general", "General options");
        add("orevolution.configuration.worldgen", "World Generation options");
        add("orevolution.configuration.data", "Global Data options");
        add("orevolution.configuration.other", "Other options");

        add("orevolution.configuration.caverns_and_chasms", "Caverns & Chasms Mod options");
        add("orevolution.configuration.oreganized", "Oreganized Mod options");
        add("orevolution.configuration.rose_gold", "Rose Gold Tier options");
        add("orevolution.configuration.electrum", "Electrum Tier options");
        add("orevolution.configuration.silver", "Silver Tier options");
        add("orevolution.configuration.copper", "Copper Tier options");
        add("orevolution.configuration.exposed_copper", "Exposed Copper Tier options");
        add("orevolution.configuration.weathered_copper", "Weathered Copper Tier options");
        add("orevolution.configuration.oxidized_copper", "Oxidized Copper Tier options");
        add("orevolution.configuration.necromium", "Necromium Tier options");
        add("orevolution.configuration.sanguine", "Sanguine Tier options");

        add("orevolution.configuration.wood", "Wood Tier options");
        add("orevolution.configuration.stone", "Stone Tier options");
        add("orevolution.configuration.tin", "Tin Tier options");
        add("orevolution.configuration.cassiterite", "Cassiterite Tier options");
        add("orevolution.configuration.iron", "Iron Tier options");
        add("orevolution.configuration.steel", "Steel Tier options");
        add("orevolution.configuration.gold", "Gold Tier options");
        add("orevolution.configuration.tungsten", "Tungsten Tier options");
        add("orevolution.configuration.platinum", "Platinum Tier options");
        add("orevolution.configuration.moonstone", "Moonstone Tier options");
        add("orevolution.configuration.diamond", "Diamond Tier options");
        add("orevolution.configuration.aethersteel", "Aethersteel Tier options");
        add("orevolution.configuration.livingstone", "Livingstone Tier options");
        add("orevolution.configuration.netherite", "Livingstone Tier options");
        add("orevolution.configuration.verdite", "Verdite Tier options");
        add("orevolution.configuration.bronze", "Bronze Tier options");
        add("orevolution.configuration.diving_bronze", "Diving Bronze Tier options");

        add("orevolution.configuration.tooltips", "Tooltip options");

        add("orevolution.configuration.weapons", "Weapon options");
        add("orevolution.configuration.durability", "Durability options");
        add("orevolution.configuration.tools", "Tool options");
        add("orevolution.configuration.main", "Main options");
        add("orevolution.configuration.armors", "Armor options");

        add("orevolution.config.weapons_powers", "Enable Powers for Weapons");
        add("orevolution.config.tools_powers", "Enable Powers for Tools");
        add("orevolution.config.armors_powers", "Enable Powers for Armor sets");

        add("orevolution.config.debug_mode", "Debug mode");
        
        add("orevolution.config.tin_tool_powers", "Tin tool powers");
        add("orevolution.config.tin_dupe_chance", "Duplication Chance (Tin tool)");
        add("orevolution.config.tin_dupe_drops", "Duplication Amount (Tin tool)");

        add("orevolution.config.tin_weapon_powers", "Tin weapon powers");
        add("orevolution.config.tin_poison_chance", "Chance to inflict Poison (Tin weapon)");
        add("orevolution.config.tin_poison_time", "Poison Duration (Tin weapon)");
        add("orevolution.config.tin_poison_amplifier", "Poison Amplifier (Tin weapon)");

        add("orevolution.config.tin_armor_powers", "Tin armor powers");

        add("orevolution.config.cassiterite_tool_powers", "Cassiterite tool powers");
        add("orevolution.config.cassiterite_dupe_chance", "Duplication Chance (Cassiterite tool)");
        add("orevolution.config.cassiterite_dupe_drops", "Duplication Amount (Cassiterite tool)");

        add("orevolution.config.cassiterite_weapon_powers", "Cassiterite weapon powers");
        add("orevolution.config.cassiterite_poison_time", "Poison Duration (Cassiterite weapon)");
        add("orevolution.config.cassiterite_poison_amplifier", "Poison Amplifier (Cassiterite weapon)");

        add("orevolution.config.cassiterite_armor_powers", "Cassiterite armor powers");
        add("orevolution.config.cassiterite_armor_attribute", "Armor Attribute Value (Cassiterite armor)");

        add("orevolution.config.gold_tool_powers", "Gold tool powers");
        add("orevolution.config.gold_damage_chance", "Avoid durability damage Chance (Gold tool)");

        add("orevolution.config.gold_weapon_powers", "Gold weapon powers");
        add("orevolution.config.gold_xp_amount", "Extra experience from Mobs (Gold weapon)");

        add("orevolution.config.gold_armor_powers", "Gold armor powers");
        add("orevolution.config.gold_residual_damage", "Residual damage from reduction (Gold armor)");

        add("orevolution.config.tungsten_tool_powers", "Tungsten tool powers");
        add("orevolution.config.tungsten_damage_chance", "Avoid durability damage Chance (Tungsten tool)");

        add("orevolution.config.tungsten_weapon_powers", "Tungsten weapon powers");
        add("orevolution.config.tungsten_xp_amount", "Extra experience from Mobs (Tungsten weapon)");

        add("orevolution.config.tungsten_armor_powers", "Tungsten armor powers");
        add("orevolution.config.tungsten_residual_damage", "Residual damage from reduction (Tungsten armor)");
        add("orevolution.config.tungsten_fire_res_time", "Fire Resistance Time (Tungsten armor)");
        add("orevolution.config.tungsten_fire_res_amplifier", "Fire Resistance Amplifier (Tungsten armor)");

        add("orevolution.config.iron_tool_powers", "Iron tool powers");
        add("orevolution.config.iron_min_speed_mult", "Min speed multiplier (Iron tool)");
        add("orevolution.config.iron_max_speed_mult", "Max speed multiplier (Iron tool)");
        add("orevolution.config.iron_exponent_speed_mult", "Durability-speed Exponent (Iron tool)");

        add("orevolution.config.iron_weapon_powers", "Iron weapon powers");
        add("orevolution.config.iron_min_damage_mult", "Min damage multiplier (Iron weapon)");
        add("orevolution.config.iron_max_damage_mult", "Max damage multiplier (Iron weapon)");
        add("orevolution.config.iron_exponent_damage_mult", "Durability-damage Exponent (Iron weapon)");

        add("orevolution.config.iron_armor_powers", "Iron armor powers");
        add("orevolution.config.iron_ignore_chance", "Ignore projectile damage chance (Iron weapon)");

        add("orevolution.config.steel_tool_powers", "Steel tool powers");
        add("orevolution.config.steel_radius", "Radius per axis (Steel tool)");

        add("orevolution.config.steel_weapon_powers", "Steel weapon powers");
        add("orevolution.config.steel_crit_mult", "Critical damage Multiplier (Steel weapon)");

        add("orevolution.config.platinum_tool_powers", "Platinum tool powers");
        add("orevolution.config.platinum_xp_mult", "Experience Multiplier (Platinum tool)");

        add("orevolution.config.platinum_weapon_powers", "Platinum weapon powers");
        add("orevolution.config.platinum_force_undead_effects", "Force-apply effects (Platinum weapon)");
        add("orevolution.config.platinum_undead_effects_time", "Undead effects Duration (Platinum weapon)");
        add("orevolution.config.platinum_undead_effects_amplifier", "Undead effects Ampplifier (Platinum weapon)");

        add("orevolution.config.platinum_armor_powers", "Platinum armor powers");
        add("orevolution.config.platinum_base_strenght_time", "Base Strength Duration (Platinum armor)");
        add("orevolution.config.platinum_strenght_amplifier", "Strength Amplifier (Platinum armor)");

        add("orevolution.config.moonstone_tool_powers", "Moonstone tool powers");
        add("orevolution.config.moonstone_xp_mult", "Experience Multiplier (Moonstone tool)");

        add("orevolution.config.moonstone_weapon_powers", "Moonstone weapon powers");
        add("orevolution.config.moonstone_force_monster_effects", "Force-apply effects (Moonstone weapon)");
        add("orevolution.config.moonstone_monster_effects_time", "Monster effects Duration (Moonstone weapon)");
        add("orevolution.config.moonstone_monster_effects_amplifier", "Monster effects Ampplifier (Moonstone weapon)");

        add("orevolution.config.moonstone_armor_powers", "Moonstone armor powers");
        add("orevolution.config.moonstone_base_strenght_time", "Base Strength Duration (Moonstone armor)");
        add("orevolution.config.moonstone_strenght_amplifier", "Strength Amplifier (Moonstone armor)");
        add("orevolution.config.moonstone_quickness_amplifier", "Quickness Amplifier (Moonstone armor)");

        add("orevolution.config.diamond_tool_powers", "Diamond tool powers");
        
        add("orevolution.config.diamond_weapon_powers", "Diamond weapon powers");
        add("orevolution.config.diamond_armored_damage", "Extra damage against Armored (Diamond weapon)");

        add("orevolution.config.diamond_armor_powers", "Diamond armor powers");
        add("orevolution.config.diamond_residual_damage", "Residual damage from reduction (Diamond armor)");

        add("orevolution.config.netherite_tool_powers", "Netherite tool powers");
        
        add("orevolution.config.netherite_weapon_powers", "Netherite weapon powers");
        add("orevolution.config.netherite_percentage_lower_than", "Percentage must be lower (Netherite weapon)");
        add("orevolution.config.netherite_hp_percentage", "Health percentage (Netherite weapon)");
        add("orevolution.config.netherite_damage_mult", "Damage Multiplier (Netherite weapon)");

        add("orevolution.config.netherite_armor_powers", "Netherite armor powers");
        add("orevolution.config.netherite_residual_damage", "Residual damage from reduction (Netherite armor)");

        add("orevolution.config.aethersteel_tool_powers", "Aethersteel tool powers");

        add("orevolution.config.aethersteel_weapon_powers", "Aethersteel weapon powers");
        add("orevolution.config.aethersteel_percentage_lower_than", "Percentage must be lower (Aethersteel weapon)");
        add("orevolution.config.aethersteel_hp_percentage", "Health percentage (Aethersteel weapon)");
        add("orevolution.config.aethersteel_damage_mult", "Damage Multiplier (Aethersteel weapon)");

        add("orevolution.config.aethersteel_armor_powers", "Aethersteel armor powers");
        add("orevolution.config.aethersteel_residual_damage", "Residual damage from reduction (Aethersteel armor)");
        add("orevolution.config.aethersteel_health_boost_amplifier", "Health Boost Amplifier (Aethersteel armor)");

        add("orevolution.config.aethersteel_keep_on_death", "Keep aethersteel items on death");

        add("orevolution.config.livingstone_tool_powers", "Livingstone tool powers");
        add("orevolution.config.livingstone_tool_dura_regen_per_tick", "Durability regeneration amount (Livingstone tool)");
        add("orevolution.config.livingstone_tool_dura_regen_cooldown", "Durability regeneration cooldown (Livingstone tool)");
        add("orevolution.config.livingstone_crop_chance", "Crop increase chance (Livingstone tool)");
        add("orevolution.config.livingstone_crop_increase", "Crop increase amount (Livingstone tool)");

        add("orevolution.config.livingstone_weapon_powers", "Livingstone weapon powers");
        add("orevolution.config.livingstone_weapon_dura_regen_per_tick", "Durability regeneration amount (Livingstone weapon)");
        add("orevolution.config.livingstone_weapon_dura_regen_cooldown", "Durability regeneration cooldown (Livingstone weapon)");
        add("orevolution.config.livingstone_petrified_chance", "Chance to inflict Petrified (Livingstone tool)");
        add("orevolution.config.livingstone_petrified_time", "Petrified Duration (Livingstone tool)");
        add("orevolution.config.livingstone_petrified_amplifier", "Petrified Amplifier (Livingstone tool)");

        add("orevolution.config.livingstone_armor_powers", "Livingstone armor powers");
        add("orevolution.config.livingstone_armor_dura_regen_per_tick", "Durability regeneration amount (Livingstone armor)");
        add("orevolution.config.livingstone_armor_dura_regen_cooldown", "Durability regeneration cooldown (Livingstone armor)");
        add("orevolution.config.livingstone_regeneration_amplifier", "Regeneration amplifier (Livingstone armor)");

        add("orevolution.config.verdite_tool_powers", "Verdite tool powers");
        add("orevolution.config.verdite_tool_dura_regen_per_tick", "Durability regeneration amount (Verdite tool)");
        add("orevolution.config.verdite_tool_dura_regen_cooldown", "Durability regeneration cooldown (Verdite tool)");
        add("orevolution.config.verdite_crop_chance", "Crop increase chance (Verdite tool)");
        add("orevolution.config.verdite_crop_increase", "Crop increase amount (Verdite tool)");

        add("orevolution.config.verdite_weapon_powers", "Verdite weapon powers");
        add("orevolution.config.verdite_weapon_dura_regen_per_tick", "Durability regeneration amount (Verdite weapon)");
        add("orevolution.config.verdite_weapon_dura_regen_cooldown", "Durability regeneration cooldown (Verdite weapon)");
        add("orevolution.config.verdite_saturation_chance", "Chance to inflict Saturation (Verdite tool)");
        add("orevolution.config.verdite_saturation_time", "Saturation Duration (Verdite tool)");
        add("orevolution.config.verdite_saturation_amplifier", "Saturation Amplifier (Verdite tool)");

        add("orevolution.config.verdite_armor_powers", "Verdite armor powers");
        add("orevolution.config.verdite_armor_dura_regen_per_tick", "Durability regeneration amount (Verdite armor)");
        add("orevolution.config.verdite_armor_dura_regen_cooldown", "Durability regeneration cooldown (Verdite armor)");
        add("orevolution.config.verdite_regeneration_amplifier", "Regeneration amplifier (Verdite armor)");
        add("orevolution.config.verdite_regeneration_time", "Regeneration Duration (Verdite armor)");

        add("orevolution.config.bronze_armor_powers", "Bronze armor powers");

        add("orevolution.config.diving_bronze_armor_powers", "Diving Bronze armor powers");
        add("orevolution.config.diving_bronze_extra_oxygen_attribute", "Extra Oxygen Attribute value (Diving Bronze armor)");

        add("orevolution.config.electrum_kinetic_damage", "Enable Kinetic Damage for Electrum");
        add("orevolution.config.electrum_speed_per_armor_piece", "Enable Speed boost per Electrum Armor piece");
        add("orevolution.config.silver_invincibility_per_armor_piece", "Enable invincibility per Silver Armor piece");

        add("orevolution.config.rose_gold_tool_powers", "Rose Gold tool powers");
        add("orevolution.config.rose_gold_max_speed_xp_level", "Max XP level for Mining Speed (Rose Gold tool)");
        add("orevolution.config.rose_gold_speed_xp_level_multiplier", "Speed per XP level Multiplier (Rose Gold tool)");

        add("orevolution.config.rose_gold_weapon_powers", "Rose Gold weapon powers");
        add("orevolution.config.rose_gold_max_damage_xp_level", "Max XP level for Attack Damage (Rose Gold weapon)");
        add("orevolution.config.rose_gold_damage_xp_level_multiplier", "Speed per XP level Multiplier (Rose Gold weapon)");

        add("orevolution.config.rose_gold_armor_powers", "Rose Gold armor powers");
        add("orevolution.config.rose_gold_extended_pickup_range_attribute", "Pick-up Range Attribute value (Rose Gold armor)");
        add("orevolution.config.rose_gold_block_interaction_range_attribute", "Block Interaction -Range Attribute value (Rose Gold armor)");

        add("orevolution.config.necromium_tool_powers", "Necromium tool powers");
        add("orevolution.config.necromium_max_speed_xp_level", "Max XP level for Mining Speed (Necromium tool)");
        add("orevolution.config.necromium_speed_xp_level_multiplier", "Speed per XP level Multiplier (Necromium tool)");

        add("orevolution.config.necromium_weapon_powers", "Necromium weapon powers");
        add("orevolution.config.necromium_max_damage_xp_level", "Max XP level for Attack Damage (Necromium weapon)");
        add("orevolution.config.necromium_damage_xp_level_multiplier", "Speed per XP level Multiplier (Necromium weapon)");

        add("orevolution.config.necromium_armor_powers", "Necromium armor powers");
        add("orevolution.config.necromium_movement_speed_attribute", "Movement Speed Attribute value (Necromium armor)");
        add("orevolution.config.necromium_sacrifice_time", "Sacrifice time (Necromium armor)");
        add("orevolution.config.necromium_sacrifice_amplifier", "Sacrifice amplifier (Necromium armor)");
        add("orevolution.config.necromium_armor_damage_percent", "Durability loss percentage on death (Necromium armor)");
        add("orevolution.config.necromium_invulnerability_time", "Invulnerability time (Necromium armor)");
        add("orevolution.config.necromium_recovered_health", "Recovered Health on death (Necromium armor)");

        add("orevolution.config.electrum_tool_powers", "Electrum tool powers");
        add("orevolution.config.electrum_min_blocks_haste", "Min blocks required for haste (Electrum tool)");
        add("orevolution.config.electrum_time_haste", "Haste duration (Electrum tool)");
        add("orevolution.config.electrum_max_haste_amplifier", "Haste amplifier (Electrum tool)");

        add("orevolution.config.electrum_weapon_powers", "Electrum weapon powers");
        add("orevolution.config.electrum_max_hits_damage", "Max damage accumulation per hit (Electrum weapon)");

        add("orevolution.config.electrum_armor_powers", "Electrum armor powers");
        add("orevolution.config.electrum_movement_speed_attribute", "Movement Speed Attribute value (Electrum armor)");
        add("orevolution.config.electrum_step_height_attribute", "Step Height Attribute value (Electrum armor)");

        add("orevolution.config.silver_tool_powers", "Silver tool powers");
        add("orevolution.config.silver_min_speed_mult", "Min speed multiplier (Silver tool)");
        add("orevolution.config.silver_max_speed_mult", "Max speed multiplier (Silver tool)");
        add("orevolution.config.silver_exponent_speed_mult", "Durability-speed Exponent (Silver tool)");

        add("orevolution.config.silver_weapon_powers", "Silver weapon powers");
        add("orevolution.config.silver_min_damage_mult", "Min damage multiplier (Silver weapon)");
        add("orevolution.config.silver_max_damage_mult", "Max damage multiplier (Silver weapon)");
        add("orevolution.config.silver_exponent_damage_mult", "Durability-damage Exponent (Silver weapon)");

        add("orevolution.config.silver_armor_powers", "Silver armor powers");
        add("orevolution.config.silver_invincibility_frames_attribute", "Invincibility Attribute value (Silver armor)");
        add("orevolution.config.silver_entity_interaction_range_attribute", "Entity Interaction Range Attribute value (Silver armor)");
        add("orevolution.config.silver_sweeping_damage_ratio_percent_attribute", "Sweeping Damage Ratio Attribute value (Silver armor)");

        add("orevolution.config.copper_tool_powers", "Copper tool powers");
        add("orevolution.config.copper_min_blocks_haste", "Min blocks required for haste (Copper tool)");
        add("orevolution.config.copper_time_haste", "Haste duration (Copper tool)");
        add("orevolution.config.copper_max_haste_amplifier", "Haste amplifier (Copper tool)");

        add("orevolution.config.copper_weapon_powers", "Copper weapon powers");
        add("orevolution.config.copper_max_hits_damage", "Max damage accumulation per hit (Copper weapon)");

        add("orevolution.config.copper_armor_powers", "Copper armor powers");
        add("orevolution.config.copper_extended_pickup_range_attribute", "Pick-up Range Attribute value (Copper armor)");
        add("orevolution.config.copper_block_interaction_range_attribute", "Block Interaction Range Attribute value (Copper armor)");

        add("orevolution.config.necromium_slowness", "Enable Slowness Infliction for Necromium");
        add("orevolution.config.gold_experience_boost", "Enable Experience Boost for Gold");
        add("orevolution.config.silver_magic_damage", "Enable Magic Damage for Silver");
        add("orevolution.config.silver_magic_protection", "Enable Magic Protection for Silver");
        add("orevolution.config.copper_slowness_per_armor_piece", "Enable Slowness per armor piece for Copper");
        add("orevolution.config.slowness_retribution_per_armor_piece", "Enable Slowness Retribution for Necromium");

        add("orevolution.config.exposed_copper_tool_powers", "Exposed Copper tool powers");
        add("orevolution.config.exposed_copper_min_blocks_haste", "Min blocks required for haste (Exposed Copper tool)");
        add("orevolution.config.exposed_copper_time_haste", "Haste duration (Exposed Copper tool)");
        add("orevolution.config.exposed_copper_max_haste_amplifier", "Haste amplifier (Exposed Copper tool)");

        add("orevolution.config.exposed_copper_weapon_powers", "Exposed Copper weapon powers");
        add("orevolution.config.exposed_copper_max_hits_damage", "Max damage accumulation per hit (Exposed Copper weapon)");

        add("orevolution.config.exposed_copper_armor_powers", "Exposed Copper armor powers");
        add("orevolution.config.exposed_copper_extended_pickup_range_attribute", "Pick-up Range Attribute value (Exposed Copper armor)");
        add("orevolution.config.exposed_copper_block_interaction_range_attribute", "Block Interaction Range Attribute value (Exposed Copper armor)");

        add("orevolution.config.weathered_copper_tool_powers", "Weathered Copper tool powers");
        add("orevolution.config.weathered_copper_min_blocks_haste", "Min blocks required for haste (Weathered Copper tool)");
        add("orevolution.config.weathered_copper_time_haste", "Haste duration (Weathered Copper tool)");
        add("orevolution.config.weathered_copper_max_haste_amplifier", "Haste amplifier (Weathered Copper tool)");

        add("orevolution.config.weathered_copper_weapon_powers", "Weathered Copper weapon powers");
        add("orevolution.config.weathered_copper_max_hits_damage", "Max damage accumulation per hit (Weathered Copper weapon)");

        add("orevolution.config.weathered_copper_armor_powers", "Weathered Copper armor powers");
        add("orevolution.config.weathered_copper_extended_pickup_range_attribute", "Pick-up Range Attribute value (Weathered Copper armor)");
        add("orevolution.config.weathered_copper_block_interaction_range_attribute", "Block Interaction Range Attribute value (Weathered Copper armor)");

        add("orevolution.config.oxidized_copper_tool_powers", "Oxidized Copper tool powers");
        add("orevolution.config.oxidized_copper_min_blocks_haste", "Min blocks required for haste (Oxidized Copper tool)");
        add("orevolution.config.oxidized_copper_time_haste", "Haste duration (Oxidized Copper tool)");
        add("orevolution.config.oxidized_copper_max_haste_amplifier", "Haste amplifier (Oxidized Copper tool)");

        add("orevolution.config.oxidized_copper_weapon_powers", "Oxidized Copper weapon powers");
        add("orevolution.config.oxidized_copper_max_hits_damage", "Max damage accumulation per hit (Oxidized Copper weapon)");

        add("orevolution.config.oxidized_copper_armor_powers", "Oxidized Copper armor powers");
        add("orevolution.config.oxidized_copper_extended_pickup_range_attribute", "Pick-up Range Attribute value (Oxidized Copper armor)");
        add("orevolution.config.oxidized_copper_block_interaction_range_attribute", "Block Interaction Range Attribute value (Oxidized Copper armor)");

        add("orevolution.config.wood_max_uses", "Wood max uses");
        add("orevolution.config.stone_max_uses", "Stone max uses");
        add("orevolution.config.verdite_max_uses", "Verdite max uses");
        add("orevolution.config.iron_max_uses", "Iron max uses");
        add("orevolution.config.steel_max_uses", "Steel max uses");
        add("orevolution.config.bronze_max_uses", "Bronze max uses");
        add("orevolution.config.platinum_max_uses", "Platinum max uses");
        add("orevolution.config.diamond_max_uses", "Diamond max uses");
        add("orevolution.config.moonstone_max_uses", "Moonstone max uses");
        add("orevolution.config.aethersteel_max_uses", "Aethersteel max uses");
        add("orevolution.config.netherite_max_uses", "Netherite max uses");
        add("orevolution.config.tin_max_uses", "tin max uses");
        add("orevolution.config.gold_max_uses", "Gold max uses");
        add("orevolution.config.tungsten_max_uses", "Tungsten max uses");
        add("orevolution.config.cassiterite_max_uses", "Cassiterite max uses");
        add("orevolution.config.livingstone_max_uses", "Livingstone max uses");

        add("orevolution.config.copper_max_uses", "Copper max uses");
        add("orevolution.config.exposed_copper_max_uses", "Exposed Copper max uses");
        add("orevolution.config.weathered_copper_max_uses", "Weathered Copper max uses");
        add("orevolution.config.oxidized_copper_max_uses", "Oxidized Copper max uses");
        add("orevolution.config.silver_max_uses", "Silver max uses");
        add("orevolution.config.electrum_max_uses", "Electrum max uses");
        add("orevolution.config.necromium_max_uses", "Necromium max uses");

        add("orevolution.configuration.capability", "Capabilities");
        add("orevolution.configuration.tier_additions", "Additions");

        add("orevolution.config.wooden_harvest_restrictions", "Wooden Harvest Restrictions");
        add("orevolution.config.stone_harvest_restrictions", "Stone Harvest Restrictions");
        add("orevolution.config.tin_harvest_restrictions", "Tin Harvest Restrictions");
        add("orevolution.config.cassiterite_harvest_restrictions", "Cassiterite Harvest Restrictions");
        add("orevolution.config.iron_harvest_restrictions", "Iron Harvest Restrictions");
        add("orevolution.config.gold_harvest_restrictions", "Gold Harvest Restrictions");
        add("orevolution.config.tungsten_harvest_restrictions", "Tungsten Harvest Restrictions");
        add("orevolution.config.steel_harvest_restrictions", "Steel Harvest Restrictions");
        add("orevolution.config.platinum_harvest_restrictions", "Platinum Harvest Restrictions");
        add("orevolution.config.moonstone_harvest_restrictions", "Moonstone Harvest Restrictions");
        add("orevolution.config.diamond_harvest_restrictions", "Diamond Harvest Restrictions");
        add("orevolution.config.netherite_harvest_restrictions", "Netherite Harvest Restrictions");
        add("orevolution.config.aethersteel_harvest_restrictions", "Aethersteel Harvest Restrictions");
        add("orevolution.config.livingstone_harvest_restrictions", "Livingstone Harvest Restrictions");
        add("orevolution.config.verdite_harvest_restrictions", "Verdite Harvest Restrictions");

        add("orevolution.config.electrum_harvest_restrictions", "Electrum Harvest Restrictions");
        add("orevolution.config.silver_harvest_restrictions", "Silver Harvest Restrictions");
        add("orevolution.config.copper_harvest_restrictions", "Copper Harvest Restrictions");
        add("orevolution.config.exposed_copper_harvest_restrictions", "Exposed Copper Harvest Restrictions");
        add("orevolution.config.weathered_copper_harvest_restrictions", "Weathered Copper Harvest Restrictions");
        add("orevolution.config.oxidized_copper_harvest_restrictions", "Oxidized Copper Harvest Restrictions");
        add("orevolution.config.necromium_harvest_restrictions", "Necromium Harvest Restrictions");

        add("orevolution.config.wooden_tiered_items", "Wooden Tiered Items");
        add("orevolution.config.stone_tiered_items", "Stone Tiered Items");
        add("orevolution.config.tin_tiered_items", "Tin Tiered Items");
        add("orevolution.config.cassiterite_tiered_items", "Cassiterite Tiered Items");
        add("orevolution.config.iron_tiered_items", "Iron Tiered Items");
        add("orevolution.config.gold_tiered_items", "Gold Tiered Items");
        add("orevolution.config.tungsten_tiered_items", "Tungsten Tiered Items");
        add("orevolution.config.steel_tiered_items", "Steel Tiered Items");
        add("orevolution.config.platinum_tiered_items", "Platinum Tiered Items");
        add("orevolution.config.moonstone_tiered_items", "Moonstone Tiered Items");
        add("orevolution.config.diamond_tiered_items", "Diamond Tiered Items");
        add("orevolution.config.netherite_tiered_items", "Netherite Tiered Items");
        add("orevolution.config.aethersteel_tiered_items", "Aethersteel Tiered Items");
        add("orevolution.config.livingstone_tiered_items", "Livingstone Tiered Items");
        add("orevolution.config.verdite_tiered_items", "Verdite Tiered Items");

        add("orevolution.config.electrum_tiered_items", "Electrum Tiered Items");
        add("orevolution.config.silver_tiered_items", "Silver Tiered Items");
        add("orevolution.config.copper_tiered_items", "Copper Tiered Items");
        add("orevolution.config.exposed_copper_tiered_items", "Exposed Copper Tiered Items");
        add("orevolution.config.weathered_copper_tiered_items", "Weathered Copper Tiered Items");
        add("orevolution.config.oxidized_copper_tiered_items", "Oxidized Copper Tiered Items");
        add("orevolution.config.necromium_tiered_items", "Necromium Tiered Items");

        add("orevolution.config.forgotten_caves_min_fog", "Forgotten Caves min. Fog");
        add("orevolution.config.forgotten_caves_max_fog", "Forgotten Caves max. Fog");

        add("orevolution.config.prioritize_terrablender_over_biolith", "Prioritize TerraBlender over Biolith for Biome Gen.");
        add("orevolution.config.generate_forgotten_cave_biome", "Enable Forgotten Caves Biome");
        add("orevolution.config.generate_geode_gardens_biome", "Enable Geode Gardens Biome");
        add("orevolution.config.enable_modded_biomes", "Enable Modded Biomes");

        add("orevolution.config.bronze_recipes", "Enable Bronze Recipes");
        add("orevolution.config.steel_recipes", "Enable Steel Recipes");
        add("orevolution.config.mob_equipment", "Enable Mob Equipment");

        add("orevolution.config.generate_pyrite_ore", "Enable Pyrite Ore(s)");
        add("orevolution.config.generate_celestite_geode", "Enable Celestite Geode(s)");

        add("orevolution.config.generate_tin_ore", "Enable Tin Ore(s)");
        add("orevolution.config.generate_platinum_ore", "Enable Platinum Ore(s)");
        add("orevolution.config.generate_moonstone_pillar", "Enable Moonstone Pillar(s)");
        add("orevolution.config.generate_limestone", "Enable Limestone");
        add("orevolution.config.generate_tungsten_ore", "Enable Tungsten Ore(s)");
        add("orevolution.config.generate_experience_ore", "Enable Experience Ore(s)");
        add("orevolution.config.generate_livingstone_ore", "Enable Livingstone");
        add("orevolution.config.generate_verdite_ore", "Enable Verdite");
        add("orevolution.config.generate_aethersteel_ore", "Enable Aethersteel");
        add("orevolution.config.generate_aetherrock_meteor", "Enable Aetherrock Meteor(s)");

        add("orevolution.config.safe_ore_breaking", "Enable Safe Ore Breaking");
        add("orevolution.config.modded_progression", "Enable Modded Progression");
        add("orevolution.config.equipment_durability", "Equipment Durability");
        add("orevolution.config.steel_efficiency_nerf", "Nerf Efficiency for Steel");

        add("orevolution.config.steel_outline", "Display 3x3 Block Outline");

        add("orevolution.config.display_coated_or_reinforced_in_name", "Display Coated/Reinforced in item name");

        add("orevolution.configuration.section.orevolution.toolstats.toml", "Tool Stat settings");
        add("orevolution.configuration.section.orevolution.toolstats.toml.title", "Tool Stat settings");

        add("orevolution.configuration.section.orevolution.startup.toml", "Debug settings");
        add("orevolution.configuration.section.orevolution.startup.toml.title", "Debug settings");

        add("orevolution.configuration.section.orevolution.powers.toml", "Power settings");
        add("orevolution.configuration.section.orevolution.powers.toml.title", "Power settings");

        add("orevolution.configuration.section.orevolution.modcompat.toml", "Mod Compat settings");
        add("orevolution.configuration.section.orevolution.modcompat.toml.title", "Mod Compat settings");

        add("orevolution.config.display_chance_type_in_block", "Display Chance Type in every block's tooltip");
        add("orevolution.config.display_common_chance_type", "Display Common Chance Type");

        add("orevolution.config.display_effects_from_armor", "Display effects from armor sets");
        add("orevolution.config.display_particle_effects_from_armor", "Display particles from effects added by armor sets");
        add("orevolution.config.display_durability_modifier", "Display durability modifiers");
        
        add("orevolution.config.warn_incorrect_tool_type", "Display incorrect tool-type warning");
        add("orevolution.config.warn_break", "Display harvest warning");

        add("orevolution.config.bronze_radar_interval", "Radar time interval");
        add("orevolution.config.bronze_radar_player_search_time", "Radar search time per player");
        
        add("orevolution.config.motion_detector_range", "Motion Detector range");
        add("orevolution.config.motion_detector_interval", "Motion Detector time interval");
        
        add("orevolution.config.geo_scanner_range", "Geo scanner range");
        add("orevolution.config.geo_scanner_interval", "Geo scanner time interval");

        add("orevolution.config.entity_loot", "Modified loot for entities");
        add("orevolution.config.chest_loot", "Modified loot for chests");

        addPower("regenerates_daylight", "Heals it's durability every %s second(s) while receiving daylight");

        addPower("duplication", "Has a chance (%s-%s) to duplicate most block drops");
        addPower("explanation.duplication", "List of chances depending on block types:");
        addPower("explanation.double_chance", " - Double Chance (E.g. Oak Leaves) -> %s");
        addPower("explanation.normal_chance", " - Common Blocks (E.g. Stone Blocks) -> %s");
        addPower("explanation.uncommon_chance", " - Uncommon blocks (E.g. Anvil) -> %s");
        addPower("explanation.ore_chance", " - Ores (E.g. Coal Ore) -> %s");
        addPower("explanation.rare_chance", " - Rare blocks (E.g. Iron Block) -> %s");
        addPower("explanation.no_chance", " - Never Duplicated (E.g. Chests) -> 0%");

        addPower("duplication_crops", "Has a %s chance to duplicate crops");
        addPower("triplication_crops", "Has a %s chance to triplicate crops");

        addPower("on_hit_effect", "Inflicts the following effect(s) to targeted mobs:");
        addPower("attacker_on_hit_effect", "Grants the following effect(s) when attacking mobs:");

        addPower("xp_increase", "Blocks give %s more Experience Points");
        addPower("xp_looting", "Mobs give +%s Experience Points after dying");

        addPower("consecutive_hits_damage", "Attacking the same target repeatedly increase damage by 1 up to %s times");
        addPower("consecutive_blocks_grants", "Each %s blocks mined, grants and increases the following effect(s):");

        addPower("avoid_damage", "Avoids durability damage on use");

        addPower("durability_speed", "Mining speed increases depending on the tool's durability");
        addPower("durability_damage", "Attack damage increases depending on the tool's durability");

        addPower("prevent_death", "Prevents death and grants the following effect(s):");
        addPower("sanguine", "Mobs are %sx times more likely to target you");

        addPower("experience_speed", "Mining speed increases depending on your Experience Level (Max. level of %s)");
        addPower("experience_damage", "Attack damage increases depending on your Experience Level (Max. level of %s)");

        addPower("speed_durability", "Mining speed decreases depending on the tool's durability");
        addPower("damage_durability", "Attack damage decreases depending on the tool's durability");

        addPower("crit_damage", "Critical strikes deal %s damage");

        addPower("on_hit_armored", "Armored Mobs receive %s damage");
        addPower("hardness_speed", "Mining speed increases depending on the block's hardness");

        addPower("extra_damage_dealt", "Targeted mobs receive %s damage");

        addPower("full_set_bonus", "Full set bonus: %s");
        addPower("equipped_set", "(%s/4)");

        addPower("area_of_effect", "Mobs within a radius of %s blocks are inflicted with the following effect(s):");

        addPower("gold_armor", "Reduces damage that bypasses armor by %s");

        addPower("armor_wearer_grants", "Grants the following effect(s):");
        addPower("armor_wearer_grants_daylight", "Grants the following effect(s) while receiving daylight:");
        addPower("armor_wearer_grants_on_hit_wearer_daylight", "Grants the following effect(s) to you when attacking and receiving daylight:");
        addPower("armor_wearer_on_attacked_wearer", "Grants the following effect(s) to you when you receive damage:");
        addPower("armor_wearer_on_attacked_target", "Inflicts the following effect(s) to the attacker when you receive damage:");

        addPower("armor_wearer_on_hit_wearer", "Grants the following effect(s) to you when attacking:");
        addPower("armor_wearer_on_hit_target", "Inflicts the following effect(s) to the target when attacking:");

        addPower("armor_immunity", "Grants immunity to the following effect(s):");
        addPower("armor_immunity_daylight", "Grants immunity to the following effect(s) when receiving daylight:");

        addPower("armor_immunity.all_harmful", "Grants immunity to every Harmful effects");
        addPower("armor_immunity.all_effects", "Grants immunity to every effect");

        addPower("netherite_armor", "When your health is below 50%, inflicts the following effect(s) on hit:");
        addPower("reinforced_netherite_armor", "While not submerged in lava, grants the following effect(s):");
        addPower("iron_armor", "Ignores all projectile damage");
        addPower("diamond_armor", "Reduces damage from kinetic sources by %s");
        addPower("explanation.diamond_armor", "Kinetic sources refers to: Falling anvils/stalactites, Falling, Mob Attacks, Projectiles and Explosions");

        addPower("armor_extended_pickup", "Increases Pick-Up Range by %s");

        addPower("attribute_increase", "Increases %s by +%s");
        addPower("attribute_decrease", "Decreases %s by -%s");

        addPower("tool_cause_effect_on_hits", "Each %s hits, inflicts the following effect(s) to the target:");
        addPower("tool_grant_effect_on_hits", "Each %s hits, grants the following effect(s):");

        addPower("autosmelt", "Automatically smelts most ores, sands, logs and crops");
        addPower("explanation.autosmelt", "This effect is disabled while Crouching");

        addPower("fire_on_hit", "Sets targeted mobs on fire for %s seconds");

        addPower("aethersteel", "After dying, returns to your inventory");

        addPower("multi_break", "Breaks blocks in a 3x3 area");
        addPower("explanation.multi_break", "Each block you mine will reduce durability by 1\n" +
                "Breaking 9 blocks results in losing 9 points of durability");
        addPower("explanation.efficiency_nerf", "Loses %s extra points of durability per efficiency level");
        addPower("explanation.efficiency_nerf_full", "Breaking 9 blocks with efficiency I results in losing %s points of durability");

        addPower("steel_durability", "Has infinite Durability at the cost of less Damage and Attack Speed");
        addPower("steel_scythe",
                "Tills blocks in a 3x3 area\n\n" +
                        "Has a chance to inflict the following effect(s) to targeted mobs:");

        add("helper.orevolution.list", " - %s");
        add("helper.orevolution.list.effect.simple", " - %s %s");
        add("helper.orevolution.list.effect.full", " - %s %s %s");

        add("item.orevolution.bronze_radar.explanation",
                "Right-click while Crouching to change between friends/personal mode\n" +
                        "While on friends mode, Right-click to change shown player"
        );

        add("actionbar.orevolution.bronze_radar.normal_mode", "My coordinates: %s");
        add("actionbar.orevolution.bronze_radar.friend_mode", "Current coordinates of %s");
        add("actionbar.orevolution.bronze_radar.friend_mode.no_target", "Couldn't find any players...");
        add("actionbar.orevolution.bronze_radar.searching", "Searching%s");

        add("message.orevolution.bronze_radar_selected", "Selected: %s");

        add("item.durability_multiplier", "Durability");

        add("item.block.duplication_type", "Duplication Type:");
        add("tag.orevolution.block.double_chance", "Double Chance");
        add("tag.orevolution.block.normal_chance", "Common");
        add("tag.orevolution.block.uncommon_chance", "Uncommon");
        add("tag.orevolution.block.ore_chance", "Ore");
        add("tag.orevolution.block.rare_chance", "Rare");
        add("tag.orevolution.block.no_chance", "Never Duplicated");

        add("item.orevolution.totem.socket.empty", "Empty Socket");
        add("item.orevolution.totem.socket.diamond", "Diamond - Beneficial effects last 2x longer (min. time of 3s)");
        add("item.orevolution.totem.socket.emerald", "Emerald - Doubles regeneration");
        add("item.orevolution.totem.socket.lapis", "Lapis Lazuli - Harmful effects are 50% shorter (min. time of 3s)");
        add("item.orevolution.totem.socket.quartz", "Quartz - Prevents hunger depletion");
        add("item.orevolution.totem.socket.celestite", "Celestine - Use to gain Night Vision for 2 minutes");
        add("item.orevolution.totem.socket.amethyst", "Amethyst - Use to gain Haste for 2 minutes");
        add("item.orevolution.totem.socket.star", "Nether Star - Doubles the effects of two other totems");
        add("item.orevolution.totem.hotbar", "Only works while in your Hotbar");

        add("item.orevolution.tungsten_reinforced", "Tungsten Reinforced");
        add("item.orevolution.tungsten_coated", "Tungsten Coated");

        add("actionbar.orevolution.cant_harvest_ore", "Your %s is too weak for this block");
        add("actionbar.orevolution.cant_harvest_block", "This block requires %s");

        add("tool.minecraft.pickaxe", "a Pickaxe");
        add("tool.minecraft.shovel", "a Shovel");
        add("tool.minecraft.hoe", "a Hoe");
        add("tool.minecraft.axe", "an Axe");
        add("tool.c.sword", "a Sword");
        add("tool.orevolution.unknown_tool", "an Unknown tool");

        add("trim_material.orevolution.platinum", "Platinum Material");
        add("trim_material.orevolution.tin", "Tin Material");
        add("trim_material.orevolution.tungsten", "Tungsten Material");
        add("trim_material.orevolution.aethersteel", "Aethersteel Material");
        add("trim_material.orevolution.livingstone", "Livingstone Material");
        add("trim_material.orevolution.verdite", "Verdite Material");

        addPower("press_key", "Hold %s to view more information");
        addPower("press_key_power", "Hold %s to view listed powers");

        addCondition("chance", "Applies %s of the time");

        addCondition("target_hp_percent.lower_than", "Targeted mob's health must be equal or lower than %s");
        addCondition("target_hp_percent.higher_than", "Targeted mob's health must be equal or higher than %s");
        addCondition("target_hp_amount", "Targeted mob's health must be equal or lower than %s Hearts");

        addCondition("player_hp_percent.lower_than", "Your health must be equal or lower than %s");
        addCondition("player_hp_percent.higher_than", "Your health must be equal or higher than %s");
        addCondition("player_hp_amount", "Your health must be equal or higher than %s Hearts");

        addCondition("target_undead", "Only applies to Undead mobs");
        addCondition("target_hostile", "Only applies to Hostile mobs");
        addCondition("target_armored", "Only applies to mobs with Armor attributes");

        addAdvTitle("tin_upgrade", "Truly a Tin Pickaxe");
        addAdvDesc("tin_upgrade", "Craft a tin pickaxe");

        addAdvTitle("obtain_platinum", "The metal of Kings");
        addAdvDesc("obtain_platinum", "Smelt a Platinum Ingot");

        addAdvTitle("platinum_armor", "Royal Attire");
        addAdvDesc("platinum_armor", "Craft a full set of Platinum Armor");

        addAdvTitle("platinum_gear", "Gaining Experience");
        addAdvDesc("platinum_gear", "Craft a Platinum Pickaxe");

        addAdvTitle("obtain_tungsten", "Ol' Reliable");
        addAdvDesc("obtain_tungsten", "Smelt or find a Tungsten Ingot");

        addAdvTitle("reinforcement", "Built to Last");
        addAdvDesc("reinforcement", "Reinforce an item with Tungsten");

        addAdvTitle("coating", "The Finishing Touch");
        addAdvDesc("coating", "Coat an item with Tungsten");

        addAdvTitle("obtain_primitive_aetherrock", "Found in the Void");
        addAdvDesc("obtain_primitive_aetherrock", "Obtain Primitive Aetherrock from a meteorite");

        addAdvTitle("aethersteel_armor", "Unstoppable Force");
        addAdvDesc("aethersteel_armor", "Get a full suit of Aethersteel armor");

        addAdvTitle("obtain_aethersteel_hoe", "Tool Without Reason");
        addAdvDesc("obtain_aethersteel_hoe", "Waste 1 Aethersteel Ingot to upgrade your Netherite Hoe");

        add(RegItems.GLOWING_BOTTLE.get(), "Spectral Bottle");
        add(RegItems.FIERCE_BOTTLE.get(), "Fierce Bottle");
        add(RegItems.LIFE_BOTTLE.get(), "Life Bottle");
        add(RegItems.LIGHTNING_BOTTLE.get(), "Lightning Bottle");

        addEffect(RegMobEffects.PETRIFIED, "petrification", "Petrified");
        addEffect(RegMobEffects.QUICKNESS, "quickness", "Quickness");
        addEffect(RegMobEffects.PURIFICATION, "purification", "Purification");
        addEffect(RegMobEffects.LESSER_PURIFICATION, "lesser_purification", "Lesser Purification");

        addEffect(RegMobEffects.INVULNERABLE, "invulnerable", "Invulnerable");
        addEffect(RegMobEffects.SACRIFICE, "sacrifice", "Sacrifice");

        add("item.orevolution.reinforced", "Tungsten-Reinforced %s");
        add("item.orevolution.coated", "Tungsten-Coated %s");

        addPotions("intoxication", "Intoxication");

//        addEffect(RegMobEffects.WEAK_SOUL, "Weakened Soul");
        
        add(RegItems.BRONZE_HORSE_ARMOR.get(), "Bronze Horse Armor");
        add(RegItems.STEEL_HORSE_ARMOR.get(), "Steel Horse Armor");

        addItem(RegItems.BRONZE_TOTEM, "Bronze Totem");
        addItem(RegItems.BRONZE_RADAR, "Radar");

        addItem(RegItems.DEAD_SEED, "Dead Seed");
        addBlock(RegBlocks.VERDITE_CROP, "Verdite Crop");

        addBlock(RegBlocks.LIVINGSTONE_BLOCK, "Block of Livingstone");
        addItem(RegItems.PETRIFIED_SEED, "Petrified Seed");
        addBlock(RegBlocks.LIVINGSTONE_CROP, "Livingstone Crop");

        addBlock(RegBlocks.CHERT, "Chert");
        addBlock(RegBlocks.CHERT_PILLAR, "Chert Pillar");
        addBlock(RegBlocks.POLISHED_CHERT, "Polished Chert");

        addItem(RegItems.CRUSHED_TUNGSTEN, "Crushed Raw Tungsten");
        addItem(RegItems.CRUSHED_AETHERSTEEL, "Crushed Raw Aethersteel");

        addItem(RegItems.FIERY_ARROW, "Fiery Arrow");

        addItem(RegItems.FOOLS_APPLE, "Golden Apple");
        addItem(RegItems.FOOLS_CARROT, "Golden Carrot");

        addItem(RegItems.PLATINUM_SHIELD, "Platinum Shield");
        addItem(FDRegistry.PLATINUM_KNIFE, "Platinum Knife");
        addItem(RegItems.PLATINUM_SWORD, "Platinum Sword");
        addItem(RegItems.PLATINUM_SHOVEL, "Platinum Shovel");
        addItem(RegItems.PLATINUM_PICKAXE, "Platinum Pickaxe");
        addItem(RegItems.PLATINUM_AXE, "Platinum Axe");
        addItem(RegItems.PLATINUM_HOE, "Platinum Hoe");
        addItem(RegItems.PLATINUM_HELMET, "Platinum Helmet");
        addItem(RegItems.PLATINUM_CHESTPLATE, "Platinum Chestplate");
        addItem(RegItems.PLATINUM_LEGGINGS, "Platinum Leggings");
        addItem(RegItems.PLATINUM_BOOTS, "Platinum Boots");

        addItem(RegItems.TIN_SHIELD, "Tin Shield");
        addItem(FDRegistry.TIN_KNIFE, "Tin Knife");
        addItem(RegItems.TIN_SWORD, "Tin Sword");
        addItem(RegItems.TIN_SHOVEL, "Tin Shovel");
        addItem(RegItems.TIN_PICKAXE, "Tin Pickaxe");
        addItem(RegItems.TIN_AXE, "Tin Axe");
        addItem(RegItems.TIN_HOE, "Tin Hoe");
        addItem(RegItems.TIN_HELMET, "Tin Helmet");
        addItem(RegItems.TIN_CHESTPLATE, "Tin Chestplate");
        addItem(RegItems.TIN_LEGGINGS, "Tin Leggings");
        addItem(RegItems.TIN_BOOTS, "Tin Boots");

        addItem(RegItems.BRONZE_HELMET, "Bronze Helmet");
        addItem(RegItems.BRONZE_CHESTPLATE, "Bronze Chestplate");
        addItem(RegItems.BRONZE_LEGGINGS, "Bronze Leggings");
        addItem(RegItems.BRONZE_BOOTS, "Bronze Boots");

        addItem(RegItems.CASSITERITE_SHIELD, "Cassiterite Shield");
        addItem(FDRegistry.CASSITERITE_KNIFE, "Cassiterite Knife");
        addItem(RegItems.CASSITERITE_SWORD, "Cassiterite Sword");
        addItem(RegItems.CASSITERITE_SHOVEL, "Cassiterite Shovel");
        addItem(RegItems.CASSITERITE_PICKAXE, "Cassiterite Pickaxe");
        addItem(RegItems.CASSITERITE_AXE, "Cassiterite Axe");
        addItem(RegItems.CASSITERITE_HOE, "Cassiterite Hoe");
        addItem(RegItems.CASSITERITE_HELMET, "Cassiterite Helmet");
        addItem(RegItems.CASSITERITE_CHESTPLATE, "Cassiterite Chestplate");
        addItem(RegItems.CASSITERITE_LEGGINGS, "Cassiterite Leggings");
        addItem(RegItems.CASSITERITE_BOOTS, "Cassiterite Boots");

        addItem(RegItems.MOONSTONE_SHIELD, "Moonstone Shield");
        addItem(FDRegistry.MOONSTONE_KNIFE, "Moonstone Knife");
        addItem(RegItems.MOONSTONE_SWORD, "Moonstone Sword");
        addItem(RegItems.MOONSTONE_SHOVEL, "Moonstone Shovel");
        addItem(RegItems.MOONSTONE_PICKAXE, "Moonstone Pickaxe");
        addItem(RegItems.MOONSTONE_AXE, "Moonstone Axe");
        addItem(RegItems.MOONSTONE_HOE, "Moonstone Hoe");
        addItem(RegItems.MOONSTONE_HELMET, "Moonstone Helmet");
        addItem(RegItems.MOONSTONE_CHESTPLATE, "Moonstone Chestplate");
        addItem(RegItems.MOONSTONE_LEGGINGS, "Moonstone Leggings");
        addItem(RegItems.MOONSTONE_BOOTS, "Moonstone Boots");

        addItem(RegItems.AETHERSTEEL_SHIELD, "Aethersteel Shield");
        addItem(FDRegistry.AETHERSTEEL_KNIFE, "Aethersteel Knife");
        addItem(RegItems.AETHERSTEEL_SWORD, "Aethersteel Sword");
        addItem(RegItems.AETHERSTEEL_SHOVEL, "Aethersteel Shovel");
        addItem(RegItems.AETHERSTEEL_PICKAXE, "Aethersteel Pickaxe");
        addItem(RegItems.AETHERSTEEL_AXE, "Aethersteel Axe");
        addItem(RegItems.AETHERSTEEL_HOE, "Aethersteel Hoe");
        addItem(RegItems.AETHERSTEEL_HELMET, "Aethersteel Helmet");
        addItem(RegItems.AETHERSTEEL_CHESTPLATE, "Aethersteel Chestplate");
        addItem(RegItems.AETHERSTEEL_LEGGINGS, "Aethersteel Leggings");
        addItem(RegItems.AETHERSTEEL_BOOTS, "Aethersteel Boots");

        addItem(RegItems.LIVINGSTONE_SHIELD, "Livingstone Shield");
        addItem(FDRegistry.LIVINGSTONE_KNIFE, "Livingstone Knife");
        addItem(RegItems.LIVINGSTONE_SWORD, "Livingstone Sword");
        addItem(RegItems.LIVINGSTONE_SHOVEL, "Livingstone Shovel");
        addItem(RegItems.LIVINGSTONE_PICKAXE, "Livingstone Pickaxe");
        addItem(RegItems.LIVINGSTONE_AXE, "Livingstone Axe");
        addItem(RegItems.LIVINGSTONE_HOE, "Livingstone Hoe");
        addItem(RegItems.LIVINGSTONE_HELMET, "Livingstone Helmet");
        addItem(RegItems.LIVINGSTONE_CHESTPLATE, "Livingstone Chestplate");
        addItem(RegItems.LIVINGSTONE_LEGGINGS, "Livingstone Leggings");
        addItem(RegItems.LIVINGSTONE_BOOTS, "Livingstone Boots");

        addItem(RegItems.VERDITE_SHIELD, "Verdite Shield");
        addItem(FDRegistry.VERDITE_KNIFE, "Verdite Knife");
        addItem(RegItems.VERDITE_SWORD, "Verdite Sword");
        addItem(RegItems.VERDITE_SHOVEL, "Verdite Shovel");
        addItem(RegItems.VERDITE_PICKAXE, "Verdite Pickaxe");
        addItem(RegItems.VERDITE_AXE, "Verdite Axe");
        addItem(RegItems.VERDITE_HOE, "Verdite Hoe");
        addItem(RegItems.VERDITE_HELMET, "Verdite Helmet");
        addItem(RegItems.VERDITE_CHESTPLATE, "Verdite Chestplate");
        addItem(RegItems.VERDITE_LEGGINGS, "Verdite Leggings");
        addItem(RegItems.VERDITE_BOOTS, "Verdite Boots");

        addItem(RegItems.STEEL_HEAVY_SHIELD, "Steel Heavy Shield");
        addItem(RegItems.STEEL_HEAVYWORK_SWORD, "Steel Heavy-Work Sword");
        addItem(RegItems.STEEL_HEAVYWORK_PICKAXE, "Steel Heavy-Work Pickaxe");
        addItem(RegItems.STEEL_HEAVYWORK_AXE, "Steel Heavy-Work Axe");
        addItem(RegItems.STEEL_HEAVYWORK_SHOVEL, "Steel Heavy-Work Shovel");
        addItem(RegItems.STEEL_HEAVYWORK_HOE, "Steel Heavy-Work Hoe");
        addBlock(RegBlocks.STEEL_ANVIL, "Heavy Anvil");

        addItem(RegItems.COPPER_NUGGET, "Copper Nugget");

        addItem(RegItems.BRONZE_DIVING_HELMET, "Bronze Diving Mask");
        addItem(RegItems.BRONZE_DIVING_CHESTPLATE, "Bronze Diving Chestplate");
        addItem(RegItems.BRONZE_DIVING_LEGGINGS, "Bronze Diving Leggings");
        addItem(RegItems.BRONZE_DIVING_BOOTS, "Bronze Diving Boots");

        addItem(RegItems.TUNGSTEN_HELMET, "Tungsten Helmet");
        addItem(RegItems.TUNGSTEN_CHESTPLATE, "Tungsten Chestplate");
        addItem(RegItems.TUNGSTEN_LEGGINGS, "Tungsten Leggings");
        addItem(RegItems.TUNGSTEN_BOOTS, "Tungsten Boots");

        addItem(RegItems.TUNGSTEN_SHIELD, "Tungsten Shield");
        addItem(FDRegistry.TUNGSTEN_KNIFE, "Tungsten Knife");
        addItem(RegItems.TUNGSTEN_SWORD, "Tungsten Sword");
        addItem(RegItems.TUNGSTEN_PICKAXE, "Tungsten Pickaxe");
        addItem(RegItems.TUNGSTEN_AXE, "Tungsten Axe");
        addItem(RegItems.TUNGSTEN_SHOVEL, "Tungsten Shovel");
        addItem(RegItems.TUNGSTEN_HOE, "Tungsten Hoe");

        addItem(RegItems.PYRITE, "Pyrite");
        addItem(RegItems.CELESTITE_SHARD, "Celestine Shard");

        addItem(RegItems.TIN_INGOT, "Tin Ingot");
        addItem(RegItems.RAW_TIN, "Raw Tin");
        addBlock(RegBlocks.TIN_BLOCK, "Block of Tin");
        addBlock(RegBlocks.RAW_TIN_BLOCK, "Block of Raw Tin");

        addItem(RegItems.CASSITERITE_INGOT, "Cassiterite Ingot");
        addItem(RegItems.RAW_CASSITERITE, "Raw Cassiterite");
        addBlock(RegBlocks.CASSITERITE_BLOCK, "Block of Cassiterite");
        addBlock(RegBlocks.RAW_CASSITERITE_BLOCK, "Block of Raw Cassiterite");

        addItem(RegItems.PLATINUM_INGOT, "Platinum Ingot");
        addItem(RegItems.RAW_PLATINUM, "Raw Platinum");
        addBlock(RegBlocks.PLATINUM_BLOCK, "Block of Platinum");
        addBlock(RegBlocks.RAW_PLATINUM_BLOCK, "Block of Raw Platinum");

        addItem(RegItems.TUNGSTEN_INGOT, "Tungsten Ingot");
        addItem(RegItems.RAW_TUNGSTEN, "Raw Tungsten");

        addItem(RegItems.BRONZE_ALLOY, "Bronze Alloy");
        addBlock(RegBlocks.BRONZE_BLOCK, "Block of Bronze");

        addItem(RegItems.STEEL_ALLOY, "Steel Alloy");
        addBlock(RegBlocks.STEEL_BLOCK, "Block of Steel");

        addItem(RegItems.VERDITE_INGOT, "Verdite Ingot");
        addBlock(RegBlocks.VERDITE_BLOCK, "Block of Verdite");

        addItem(RegItems.AETHERSTEEL_INGOT, "Aethersteel Ingot");
        addItem(RegItems.AETHERSTEEL_CHUNK, "Aethersteel Chunk");
        addBlock(RegBlocks.AETHERSTEEL_BLOCK, "Block of Aethersteel");

        addItem(RegItems.QUARTZ_CHIP, "Quartz Chip");

        addItem(RegItems.PROFESSIONAL_FIREWORK_ROCKET, "Professional Firework Rocket");

        addItem(RegItems.MOTION_DETECTOR, "Motion Detector");
        addItem(RegItems.GEO_SCANNER, "Geo Scanner");

        addSmithingTemplateTips(RegItems.BASIC_TEMPLATE, "basic",
                "Basic Upgrade",
                "Any Equipment",
                "Any stronger ingredient",
                "Add Any armor, weapon, or tool",
                "Add a stronger ingredient");

        add("upgrade.orevolution.downgrade", "Equipment Downgrade");
        addItem(RegItems.DOWNGRADE_TEMPLATE, "Smithing Template");
        add("item.orevolution.smithing_template.downgrade.applies_to", "Any Equipment");
        add("item.orevolution.smithing_template.downgrade.ingredients", "Any weaker ingredient");
        add("item.orevolution.smithing_template.downgrade.base_slot_description", "Add Any armor, weapon, or tool");
        add("item.orevolution.smithing_template.downgrade.additions_slot_description", "Add a weaker ingredient");

        addSmithingTemplateTips(RegItems.REINFORCED_TEMPLATE, "reinforced",
                "Reinforcing Upgrade",
                "Any item with durability",
                "Tungsten Ingot",
                "Add any item with durability",
                "Add Tungsten Ingot");
        addSmithingTemplateTips(RegItems.COATING_TEMPLATE, "coating",
                "Coating Upgrade",
                "Any Equipment",
                "Tungsten Ingot",
                "Add any armor, weapon, or tool",
                "Add Tungsten Ingot");
        addSmithingTemplateTips(RegItems.AETHERSTEEL_TEMPLATE, "aethersteel",
                "Aether Upgrade",
                "Netherite Equipment",
                "Aethersteel Ingot",
                "Add Netherite armor, weapon, or tool",
                "Add Aethersteel Ingot");

        addItem(RegItems.VINNELIO, "Vinnelio");
        addItem(RegItems.ANCIENT_FRUIT, "Ancient Fruit");
        addItem(RegItems.ANCIENT_STEW, "Ancient Stew");

        addItem(RegItems.ROTTEN_STEW, "Rotten Stew");
        addItem(RegItems.ENRICHED_EYE, "Enriched Eye");

        addItem(RegItems.TIN_NUGGET, "Tin Nugget");
        addItem(RegItems.CASSITERITE_NUGGET, "Cassiterite Nugget");
        addItem(RegItems.PLATINUM_NUGGET, "Platinum Nugget");
        addItem(RegItems.TUNGSTEN_NUGGET, "Tungsten Nugget");
        addItem(RegItems.VERDITE_NUGGET, "Verdite Nugget");
        addItem(RegItems.LIVINGSTONE_SHARD, "Livingstone Shard");

        addItem(RegItems.VERDITE_APPLE, "Verdite Apple");
        addItem(RegItems.VERDITE_SPIDER_EYE, "Verdite Spider Eye");

        addItem(RegItems.PLATINUM_BERRIES, "Platinum Berries");
        addItem(RegItems.PLATINUM_APPLE, "Platinum Apple");

        addBlock(RegBlocks.BUDDING_CELESTITE, "Budding Celestine");
        addBlock(RegBlocks.CELESTITE_CLUSTER, "Celestine Cluster");
        addBlock(RegBlocks.SMALL_CELESTITE_BUD, "Small Celestine Bud");
        addBlock(RegBlocks.MEDIUM_CELESTITE_BUD, "Medium Celestine Bud");
        addBlock(RegBlocks.LARGE_CELESTITE_BUD, "Large Celestine Bud");
        addBlock(RegBlocks.CELESTITE_BLOCK, "Block of Celestine");
        addBlock(RegBlocks.PYRITE_BLOCK, "Block of Pyrite");
        addBlock(RegBlocks.QUARTZOLITE, "Quartzolite");
        addBlock(RegBlocks.STEEL_BARS, "Steel Bars");
        addBlock(RegBlocks.VERDITE_BRICKS, "Verdite Bricks");
        addBlock(RegBlocks.LIVINGSTONE_BRICKS, "Livingstone Bricks");
        addBlock(RegBlocks.TIN_ORE, "Tin Ore");
        addBlock(RegBlocks.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
        addBlock(RegBlocks.CASSITERITE_ORE, "Cassiterite Ore");
        addBlock(RegBlocks.DEEPSLATE_CASSITERITE_ORE, "Deepslate Cassiterite Ore");
        addBlock(RegBlocks.NETHER_CASSITERITE_ORE, "Nether Cassiterite Ore");
        addBlock(RegBlocks.PLATINUM_ORE, "Platinum Ore");
        addBlock(RegBlocks.DEEPSLATE_PLATINUM_ORE, "Deepslate Platinum Ore");
        addBlock(RegBlocks.NETHER_TUNGSTEN_ORE, "Nether Tungsten Ore");
        addBlock(RegBlocks.RAW_TUNGSTEN_BLOCK, "Block of Raw Tungsten");
        
        addBlock(RegBlocks.TUNGSTEN_BLOCK, "Block of Tungsten");
        addBlock(RegBlocks.POLISHED_TUNGSTEN, "Polished Tungsten Block");
        addBlock(RegBlocks.CUT_TUNGSTEN_BLOCK, "Cut Tungsten");
        addBlock(RegBlocks.CHISELED_TUNGSTEN_BLOCK, "Chiseled Tungsten");
        addBlock(RegBlocks.CHISELED_TUNGSTEN_BRICKS, "Chiseled Tungsten Bricks");
        addBlock(RegBlocks.TUNGSTEN_BRICKS, "Tungsten Bricks");
        addBlock(RegBlocks.TUNGSTEN_BARS, "Tungsten Bars");

        addBlock(RegBlocks.DECAYING_TUNGSTEN_BLOCK, "Decaying Block of Tungsten");
        addBlock(RegBlocks.POLISHED_DECAYING_TUNGSTEN, "Decaying Polished Tungsten Block");
        addBlock(RegBlocks.CUT_DECAYING_TUNGSTEN_BLOCK, "Decaying Cut Tungsten");
        addBlock(RegBlocks.CHISELED_DECAYING_TUNGSTEN_BLOCK, "Decaying Chiseled Tungsten");
        addBlock(RegBlocks.CHISELED_DECAYING_TUNGSTEN_BRICKS, "Decaying Chiseled Tungsten Bricks");
        addBlock(RegBlocks.DECAYING_TUNGSTEN_BRICKS, "Decaying Tungsten Bricks");
        addBlock(RegBlocks.DECAYING_TUNGSTEN_BARS, "Decaying Tungsten Bars");

        addBlock(RegBlocks.CORRODED_TUNGSTEN_BLOCK, "Corroded Block of Tungsten");
        addBlock(RegBlocks.POLISHED_CORRODED_TUNGSTEN, "Corroded Polished Tungsten Block");
        addBlock(RegBlocks.CUT_CORRODED_TUNGSTEN_BLOCK, "Corroded Cut Tungsten");
        addBlock(RegBlocks.CHISELED_CORRODED_TUNGSTEN_BLOCK, "Corroded Chiseled Tungsten");
        addBlock(RegBlocks.CHISELED_CORRODED_TUNGSTEN_BRICKS, "Corroded Chiseled Tungsten Bricks");
        addBlock(RegBlocks.CORRODED_TUNGSTEN_BRICKS, "Corroded Tungsten Bricks");
        addBlock(RegBlocks.CORRODED_TUNGSTEN_BARS, "Corroded Tungsten Bars");

        addBlock(RegBlocks.TUNGSTEN_SPONGE, "Tungsten Sponge");
        addBlock(RegBlocks.HOT_TUNGSTEN_SPONGE, "Hot Tungsten Sponge");


        addBlock(RegBlocks.NETHER_XP_ORE, "Nether Experience Ore");
        addBlock(RegBlocks.END_XP_ORE, "End Experience Ore");
        addBlock(RegBlocks.RHYOLITE_EMERALD_ORE, "Rhyolite Emerald Ore");
        addBlock(RegBlocks.RHYOLITE_EMERALD_ORE_CLUMP, "Rhyolite Emerald Ore Deposit");
        addBlock(RegBlocks.AETHERROCK, "Aetherrock");
        addBlock(RegBlocks.AETHERROCK_TILES, "Aetherrock Tiles");
        addBlock(RegBlocks.POLISHED_AETHERROCK, "Polished Aetherrock");
        addBlock(RegBlocks.AETHERROCK_BRICKS, "Aetherrock Bricks");
        addBlock(RegBlocks.CRACKED_AETHERROCK_BRICKS, "Cracked Aetherrock Bricks");
        addBlock(RegBlocks.CHERT_BRICKS, "Chert Bricks");
        addBlock(RegBlocks.RHYOLITE_BRICKS, "Rhyolite Bricks");
        addBlock(RegBlocks.CELESTITE_BRICKS, "Celestine Bricks");
        addBlock(RegBlocks.POLISHED_CELESTITE, "Polished Celestine");
        addBlock(RegBlocks.PRIMITIVE_AETHERROCK, "Primitive Aetherrock");
        addBlock(RegBlocks.CUT_STEEL_BLOCK, "Cut Steel");
        addBlock(RegBlocks.BRONZE_TILES, "Bronze Tiles");
        addBlock(RegBlocks.STEEL_PILLAR, "Steel Pillar");
        addBlock(RegBlocks.STEEL_DOOR, "Steel Door");
        addBlock(RegBlocks.STEEL_TRAPDOOR, "Steel Trapdoor");
        addBlock(RegBlocks.TIN_BRICKS, "Tin Bricks");
        addBlock(RegBlocks.MOONSTONE, "Moonstone");
        addBlock(RegBlocks.RHYOLITE_ENCRUSTED_MOONSTONE, "Rhyolite Encrusted Moonstone");
        addBlock(RegBlocks.BASALT_ENCRUSTED_MOONSTONE, "Basalt Encrusted Moonstone");
        addBlock(RegBlocks.STEEL_GRATE, "Steel Grate");

        addBlock(RegBlocks.TIN_LANTERN, "Tin Lantern");
        addBlock(RegBlocks.PLATINUM_LANTERN, "Platinum Lantern");
        addBlock(RegBlocks.BRONZE_LANTERN, "Bronze Lantern");
        addBlock(RegBlocks.GOLDEN_LANTERN, "Golden Lantern");
        addBlock(RegBlocks.TIN_SOUL_LANTERN, "Tin Soul Lantern");
        addBlock(RegBlocks.PLATINUM_SOUL_LANTERN, "Platinum Soul Lantern");
        addBlock(RegBlocks.BRONZE_SOUL_LANTERN, "Bronze Soul Lantern");
        addBlock(RegBlocks.GOLDEN_SOUL_LANTERN, "Golden Soul Lantern");

        addBlock(RegBlocks.TIN_TILES, "Tin Tiles");
        addBlock(RegBlocks.PLATINUM_TILES, "Platinum Tiles");
        addBlock(RegBlocks.GOLD_TILES, "Golden Tiles");
        addBlock(RegBlocks.PLATINUM_PILLAR, "Platinum Pillar");
        addBlock(RegBlocks.GOLD_PILLAR, "Golden Pillar");
        addBlock(RegBlocks.BRONZE_BARS, "Bronze Bars");
        addBlock(RegBlocks.GOLD_BARS, "Golden Bars");
        addBlock(RegBlocks.TIN_BARS, "Tin Bars");
        addBlock(RegBlocks.PLATINUM_BARS, "Platinum Bars");
        addBlock(RegBlocks.POLISHED_AETHERROCK_WALL, "Polished Aetherrock Wall");
        addBlock(RegBlocks.POLISHED_AETHERROCK_STAIRS, "Polished Aetherrock Stairs");
        addBlock(RegBlocks.POLISHED_AETHERROCK_SLAB, "Polished Aetherrock Slab");
        addBlock(RegBlocks.AETHERROCK_WALL, "Aetherrock Wall");
        addBlock(RegBlocks.AETHERROCK_STAIRS, "Aetherrock Stairs");
        addBlock(RegBlocks.AETHERROCK_SLAB, "Aetherrock Slab");
        addBlock(RegBlocks.AETHERROCK_BRICKS_WALL, "Aetherrock Bricks Wall");
        addBlock(RegBlocks.AETHERROCK_BRICKS_STAIRS, "Aetherrock Bricks Stairs");
        addBlock(RegBlocks.AETHERROCK_BRICKS_SLAB, "Aetherrock Bricks Slab");

        addBlock(RegBlocks.CHERT_WALL, "Chert Wall");
        addBlock(RegBlocks.CHERT_STAIRS, "Chert Stairs");
        addBlock(RegBlocks.CHERT_SLAB, "Chert Slab");
        addBlock(RegBlocks.POLISHED_CHERT_WALL, "Polished Chert Wall");
        addBlock(RegBlocks.POLISHED_CHERT_STAIRS, "Polished Chert Stairs");
        addBlock(RegBlocks.POLISHED_CHERT_SLAB, "Polished Chert Slab");
        addBlock(RegBlocks.CHERT_BRICKS_WALL, "Chert Bricks Wall");
        addBlock(RegBlocks.CHERT_BRICKS_STAIRS, "Chert Bricks Stairs");
        addBlock(RegBlocks.CHERT_BRICKS_SLAB, "Chert Bricks Slab");

        addBlock(RegBlocks.RHYOLITE_WALL, "Rhyolite Wall");
        addBlock(RegBlocks.RHYOLITE_STAIRS, "Rhyolite Stairs");
        addBlock(RegBlocks.RHYOLITE_SLAB, "Rhyolite Slab");
        addBlock(RegBlocks.POLISHED_RHYOLITE_WALL, "Polished Rhyolite Wall");
        addBlock(RegBlocks.POLISHED_RHYOLITE_STAIRS, "Polished Rhyolite Stairs");
        addBlock(RegBlocks.POLISHED_RHYOLITE_SLAB, "Polished Rhyolite Slab");
        addBlock(RegBlocks.RHYOLITE_BRICKS_WALL, "Rhyolite Bricks Wall");
        addBlock(RegBlocks.RHYOLITE_BRICKS_STAIRS, "Rhyolite Bricks Stairs");
        addBlock(RegBlocks.RHYOLITE_BRICKS_SLAB, "Rhyolite Bricks Slab");

        addBlock(RegBlocks.POLISHED_LIVINGSTONE_WALL, "Polished Livingstone Wall");
        addBlock(RegBlocks.POLISHED_LIVINGSTONE_STAIRS, "Polished Livingstone Stairs");
        addBlock(RegBlocks.POLISHED_LIVINGSTONE_SLAB, "Polished Livingstone Slab");
        addBlock(RegBlocks.LIVINGSTONE_BRICKS_WALL, "Livingstone Bricks Wall");
        addBlock(RegBlocks.LIVINGSTONE_BRICKS_STAIRS, "Livingstone Bricks Stairs");
        addBlock(RegBlocks.LIVINGSTONE_BRICKS_SLAB, "Livingstone Bricks Slab");

        addBlock(RegBlocks.CUT_STEEL_SLAB, "Cut Steel Slab");
        addBlock(RegBlocks.CUT_STEEL_STAIRS, "Cut Steel Stairs");

        addBlock(RegBlocks.CUT_TUNGSTEN_SLAB, "Cut Tungsten Slab");
        addBlock(RegBlocks.CUT_TUNGSTEN_STAIRS, "Cut Tungsten Slab");

        addBlock(RegBlocks.TUNGSTEN_BRICKS_SLAB, "Tungsten Bricks Slab");
        addBlock(RegBlocks.TUNGSTEN_BRICKS_STAIRS, "Tungsten Bricks Stairs");

        addBlock(RegBlocks.POLISHED_TUNGSTEN_SLAB, "Polished Tungsten Slab");
        addBlock(RegBlocks.POLISHED_TUNGSTEN_STAIRS, "Polished Tungsten Stairs");

        addBlock(RegBlocks.AMETHYST_BRICKS_WALL, "Amethyst Bricks Wall");
        addBlock(RegBlocks.AMETHYST_BRICKS_STAIRS, "Amethyst Bricks Stairs");
        addBlock(RegBlocks.AMETHYST_BRICKS_SLAB, "Amethyst Bricks Slab");
        addBlock(RegBlocks.POLISHED_AMETHYST_WALL, "Polished Amethyst Wall");
        addBlock(RegBlocks.POLISHED_AMETHYST_STAIRS, "Polished Amethyst Stairs");
        addBlock(RegBlocks.POLISHED_AMETHYST_SLAB, "Polished Amethyst Slab");

        addBlock(RegBlocks.CELESTITE_BRICKS_WALL, "Celestine Bricks Wall");
        addBlock(RegBlocks.CELESTITE_BRICKS_STAIRS, "Celestine Bricks Stairs");
        addBlock(RegBlocks.CELESTITE_BRICKS_SLAB, "Celestine Bricks Slab");
        addBlock(RegBlocks.POLISHED_CELESTITE_WALL, "Polished Celestine Wall");
        addBlock(RegBlocks.POLISHED_CELESTITE_STAIRS, "Polished Celestine Stairs");
        addBlock(RegBlocks.POLISHED_CELESTITE_SLAB, "Polished Celestine Slab");

        addBlock(RegBlocks.POLISHED_AMETHYST, "Polished Amethyst");
        addBlock(RegBlocks.AMETHYST_BRICKS, "Amethyst Bricks");

        addBlock(RegBlocks.CORELIO, "Corelio");
        addBlock(RegBlocks.LARGE_CORELIO, "Large Corelio");
        addBlock(RegBlocks.UNKNOWN_ROOTS, "Unknown Roots");
        addBlock(RegBlocks.UNKNOWN_ROOTS_BLOCK, "Block of Unknown Roots");
        addBlock(RegBlocks.EMERALD_CLUSTER, "Emerald Cluster");
        addBlock(RegBlocks.PRISMARINE_CLUSTER, "Prismarine Cluster");
        addBlock(RegBlocks.VINNELIO, "Vinnelio");
        addBlock(RegBlocks.VINNELIO_PLANT, "Vinnelio");
        addBlock(RegBlocks.RHYOLITE, "Rhyolite");
        addBlock(RegBlocks.RHYOLITE_PILLAR, "Rhyolite Pillar");
        addBlock(RegBlocks.POLISHED_RHYOLITE, "Polished Rhyolite");
        addBlock(RegBlocks.POLISHED_LIVINGSTONE, "Polished Livingstone");

        addBlock(RegBlocks.RDX, "RDX");

        addItem(BackportRegistry.AETHERSTEEL_SPEAR, "Aethersteel Spear");
        addItem(BackportRegistry.TIN_SPEAR, "Tin Spear");
        addItem(BackportRegistry.VERDITE_SPEAR, "Verdite Spear");
        addItem(BackportRegistry.PLATINUM_SPEAR, "Platinum Spear");
        addItem(BackportRegistry.LIVINGSTONE_SPEAR, "Livingstone Spear");
        addItem(BackportRegistry.MOONSTONE_SPEAR, "Moonstone Spear");
        addItem(BackportRegistry.CASSITERITE_SPEAR, "Cassiterite Spear");
        addItem(BackportRegistry.TUNGSTEN_SPEAR, "Tungsten Spear");

        add("tooltip.orevolution.lunar_lantern_tooltip",
                "Inflicts nearby Monsters to Glow \n" +
                "Right-click to enable/disable the effect");

//        addItem(RegItemsAE.TIN_ARROW, "Tin-Coated Arrow");
//        addItem(RegItemsAE.PLATINUM_ARROW, "Platinum-Coated Arrow");
//        addItem(RegItemsAE.AETHERSTEEL_ARROW, "Aethersteel-Coated Arrow");
//        addItem(RegItemsAE.TIN_BOW, "Tin-Reinforced Bow");
//        addItem(RegItemsAE.PLATINUM_BOW, "Platinum-Reinforced Bow");
//        addItem(RegItemsAE.AETHERSTEEL_BOW, "Aethersteel-Reinforced Bow");
//
//        addEntityType(RegEntityTypesAE.TIN_ARROW, "Tin-Coated Arrow");
//        addEntityType(RegEntityTypesAE.PLATINUM_ARROW, "Platinum-Coated Arrow");
//        addEntityType(RegEntityTypesAE.AETHERSTEEL_ARROW, "Aethersteel-Coated Arrow");
    }
}
