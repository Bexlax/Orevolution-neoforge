package net.bexla.orevolution.content.types;

import com.mojang.logging.LogUtils;
import net.bexla.orevolution.content.data.utility.OrevolutionUtils;
import net.bexla.orevolution.content.interfaces.IProgressRule;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.TriState;

import java.lang.reflect.Field;
import java.util.*;
import java.util.function.Supplier;

public final class TierModifiers {

    private static final Map<Tier, Supplier<Integer>> DURABILITY = new IdentityHashMap<>();
    private static final Map<Tier, List<IProgressRule>> RULES = new IdentityHashMap<>();
    private static final Map<Tier, Supplier<? extends List<? extends String>>> TIERED_ITEMS = new IdentityHashMap<>();
    private static final Map<Enum<?>, List<Tier>> TIER_GROUP_ID = new HashMap<>();
    private static final Map<Enum<?>, List<Holder<ArmorMaterial>>> MATERIAL_GROUP_ID = new HashMap<>();

    private TierModifiers() {}

    public static void registerAdditionalTieredItems(Tier tier, Supplier<? extends List<? extends String>> entries) {
        TIERED_ITEMS.put(tier, entries);
    }

    public static void registerDurability(Tier tier, Supplier<Integer> supplier) {
        DURABILITY.put(tier, supplier);
    }

    public static void registerRule(Tier tier, IProgressRule rule) {
        RULES.computeIfAbsent(tier, t -> new ArrayList<>()).add(rule);
    }


    /**
     * (mainly used for tier powers)
     * @param groupID the ID that groups your tier with other similar ones. eg: every tier corresponding to Tin can be registered under the groupID "tin"
     */
    public static void registerGroupID(Enum<?> groupID, Tier tier) {
        TIER_GROUP_ID.computeIfAbsent(groupID, t -> new ArrayList<>()).add(tier);
    }

    /**
     * (mainly used for armor powers)
     * @param groupID the ID that groups your armor material with other similar ones. eg: every tier corresponding to Tin can be registered under the groupID "tin"
     */
    public static void registerGroupID(Enum<?> groupID, Holder<ArmorMaterial> tier) {
        MATERIAL_GROUP_ID.computeIfAbsent(groupID, t -> new ArrayList<>()).add(tier);
    }

    public static void registerDefaults(Tier tier, Holder<ArmorMaterial> material, Enum<?> groupID, Supplier<Integer> supplier, Supplier<? extends List<? extends String>> blocks, Supplier<? extends List<? extends String>> items) {
        registerGroupID(groupID, tier);
        if(material != null) registerGroupID(groupID, material);
        registerDefaults(tier, supplier, blocks, items);
    }

    public static void registerDefaults(Tier tier, Supplier<Integer> supplier, Supplier<? extends List<? extends String>> blocks, Supplier<? extends List<? extends String>> items) {
        registerDurability(tier, supplier);
        registerRule(tier, IProgressRule.incorrectList(blocks));
        registerAdditionalTieredItems(tier, items);
    }

    public static List<Tier> getTiersFromGroup(Enum<?> groupID) {
        List<Tier> tiers = TIER_GROUP_ID.get(groupID);
        return tiers != null? tiers : List.of();
    }

    public static List<Holder<ArmorMaterial>> getMaterialFromGroup(Enum<?> groupID) {
        List<Holder<ArmorMaterial>> maetrials = MATERIAL_GROUP_ID.get(groupID);
        return maetrials != null? maetrials : List.of();
    }

    public static int getMaxUses(Tier tier, int defaultUses) {
        Supplier<Integer> supplier = DURABILITY.get(tier);
        return supplier != null ? supplier.get() : defaultUses;
    }

    public static Tier adhereToTier(ItemStack stack) {
        for (Map.Entry<Tier, Supplier<? extends List<? extends String>>> entry : TIERED_ITEMS.entrySet()) {
            List<? extends String> currentEntries = entry.getValue().get();

            ItemRestrictionCache cache = CACHED_TIER_ITEMS.computeIfAbsent(
                    entry.getKey(), tier -> new ItemRestrictionCache()
            );

            if (currentEntries != cache.cachedEntries) {
                cache.cachedEntries = currentEntries;
                cache.restrictions = parseItemRestrictions(currentEntries);
            }

            for (ItemRestriction restriction : cache.restrictions) {
                if (restriction.matches(stack)) {
                    return entry.getKey();
                }
            }
        }

        return null;
    }

    private static final Map<Tier, ItemRestrictionCache> CACHED_TIER_ITEMS = new HashMap<>();

    private static List<ItemRestriction> parseItemRestrictions(List<? extends String> entries) {
        List<ItemRestriction> restrictions = new ArrayList<>();

        for (String entry : entries) {
            if (entry == null || entry.isBlank()) continue;

            if (entry.startsWith("#")) {
                ResourceLocation id = ResourceLocation.parse(entry.substring(1));

                restrictions.add(new ItemTagRestriction(
                        TagKey.create(Registries.ITEM, id)
                ));
            } else {
                restrictions.add(new ItemIdRestriction(
                        ResourceLocation.parse(entry)
                ));
            }
        }

        return List.copyOf(restrictions);
    }

    private interface ItemRestriction {
        boolean matches(ItemStack stack);
    }

    private record ItemIdRestriction(ResourceLocation id) implements ItemRestriction {
        @Override
        public boolean matches(ItemStack stack) {
            return BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(id);
        }
    }

    private record ItemTagRestriction(TagKey<Item> tag) implements ItemRestriction {
        @Override
        public boolean matches(ItemStack stack) {
            return stack.is(tag);
        }
    }

    private static class ItemRestrictionCache {
        private List<? extends String> cachedEntries;
        private List<ItemRestriction> restrictions = List.of();
    }

    public static TriState isCorrectForDrops(ItemStack stack, BlockState state) {
        Tier tier = adhereToTier(stack);

        if (tier == null) {
            if (!(stack.getItem() instanceof TieredItem item)) {
                return TriState.DEFAULT;
            }

            tier = item.getTier();
        }

        List<IProgressRule> rules = RULES.get(tier);

        if (rules == null) {
            return TriState.DEFAULT;
        }

        for (IProgressRule rule : rules) {
            TriState result = rule.evaluate(stack, state);

            if (result != TriState.DEFAULT) {
                return result;
            }
        }

        return TriState.DEFAULT;
    }
}