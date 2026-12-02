package net.bexla.orevolution.events;

import com.teamabnormals.caverns_and_chasms.common.item.SanguineArmorItem;
import com.teamabnormals.caverns_and_chasms.common.item.copper.CopperArmorItem;
import com.teamabnormals.caverns_and_chasms.common.item.necromium.NecromiumArmorItem;
import com.teamabnormals.caverns_and_chasms.core.registry.CCAttributes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import galena.oreganized.argentum.index.ArgentumAttributes;
import galena.oreganized.argentum.index.ArgentumItems;
import galena.oreganized.electrum.index.ElectrumAttributes;
import galena.oreganized.electrum.index.ElectrumItems;
import net.bexla.orevolution.Orevolution;
import net.bexla.orevolution.OrevolutionConfig;
import net.bexla.orevolution.content.data.Corrode;
import net.bexla.orevolution.content.data.ModList;
import net.bexla.orevolution.content.data.OrevolutionTiers;
import net.bexla.orevolution.content.types.menu.SteelAnvilScreen;
import net.bexla.orevolution.content.types.packets.AvoidDeathEffectPayload;
import net.bexla.orevolution.init.RegDataComponents;
import net.bexla.orevolution.init.RegItems;
import net.bexla.orevolution.init.RegMenus;
import net.bexla.orevolution.init.RegMobEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.living.*;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

import java.util.Iterator;
import java.util.List;

import static net.bexla.orevolution.Orevolution.lc;

@EventBusSubscriber(modid = Orevolution.MODID)
public class MiscSubscriber {
    @SubscribeEvent
    public static void onShieldBlock(LivingShieldBlockEvent event) {
        if(!event.getBlocked()) return;

        DamageSource source = event.getDamageSource();
        Entity entity = source.getEntity();

        if(entity != null && !(entity instanceof LivingEntity)) return;

        if(event.getEntity().getUseItem().getOrDefault(RegDataComponents.COATED, false)) {
            entity.hurt(new DamageSource(entity.damageSources().damageTypes.getHolderOrThrow(DamageTypes.PLAYER_ATTACK), event.getEntity()), event.getBlockedDamage() * 0.6f);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        Inventory inventory = player.getInventory();

        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            ItemStack replacement = replaceDeprecatedItem(stack);

            if (replacement != stack) {
                inventory.setItem(i, replacement);
            }
        }
    }

    @SubscribeEvent
    public static void onContainerOpen(PlayerContainerEvent.Open event) {
        AbstractContainerMenu menu = event.getContainer();

        for (Slot slot : menu.slots) {
            ItemStack stack = slot.getItem();

            ItemStack replacement = replaceDeprecatedItem(stack);

            if (replacement != stack) {
                slot.set(replacement);
            }
        }
    }

    private static ItemStack replaceDeprecatedItem(ItemStack stack) {
        boolean reinforce = false;

        if (stack.is(RegItems.R_HELMET.get())) {
            stack = stack.transmuteCopy(Items.NETHERITE_HELMET);
            reinforce = true;
        }
        if (stack.is(RegItems.R_CHESTPLATE.get())) {
            stack = stack.transmuteCopy(Items.NETHERITE_CHESTPLATE);
            reinforce = true;
        }
        if (stack.is(RegItems.R_LEGGINGS.get())) {
            stack = stack.transmuteCopy(Items.NETHERITE_LEGGINGS);
            reinforce = true;
        }
        if (stack.is(RegItems.R_BOOTS.get())) {
            stack = stack.transmuteCopy(Items.NETHERITE_BOOTS);
            reinforce = true;
        }

        if(reinforce) {
            stack.set(RegDataComponents.REINFORCED.get(), true);
            stack.set(RegDataComponents.MAX_DAMAGE_MULTIPLIER.get(), stack.getItem() instanceof ArmorItem? 1.8 : 1.5D);
            stack.set(DataComponents.FIRE_RESISTANT, Unit.INSTANCE);
        }

        return stack;
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(RegMenus.STEEL_ANVIL.get(), SteelAnvilScreen::new);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onItemAttributes(ItemAttributeModifierEvent event) {

        if(ModList.OELECTRUM.isLoaded()) {
            if (!OrevolutionConfig.MODCOMPAT.kineticDamage.get()) {
                event.removeIf(entry -> {
                    List<DeferredItem<Item>> tools = List.of(
                            ElectrumItems.ELECTRUM_SWORD,
                            ElectrumItems.ELECTRUM_PICKAXE,
                            ElectrumItems.ELECTRUM_AXE,
                            ElectrumItems.ELECTRUM_SHOVEL,
                            ElectrumItems.ELECTRUM_HOE
                    );
                    for (DeferredItem<Item> electrum : tools) {
                        if (event.getItemStack().getItem() == electrum.get()) {
                            return entry.attribute().equals(ElectrumAttributes.KINETIC_DAMAGE);
                        }
                    }
                    return false;
                });
            }

            if (!OrevolutionConfig.MODCOMPAT.speedPerArmorPiece.get()) {
                event.removeIf(entry -> {
                    for (DeferredItem<ArmorItem> electrum : ElectrumItems.electrumArmor().toList()) {
                        if (event.getItemStack().getItem() == electrum.get()) {
                            return entry.attribute().equals(Attributes.MOVEMENT_SPEED);
                        }
                    }
                    return false;
                });
            }
        }

        if(ModList.OARGENTUM.isLoaded() && !OrevolutionConfig.MODCOMPAT.invincibilityPerArmorPiece.get()) {
            event.removeIf(entry -> {
                List<DeferredItem<ArmorItem>> armor = List.of(
                        ArgentumItems.SILVER_BOOTS,
                        ArgentumItems.SILVER_LEGGINGS,
                        ArgentumItems.SILVER_CHESTPLATE,
                        ArgentumItems.SILVER_HELMET
                );
                for (DeferredItem<ArmorItem> silver : armor) {
                    if (event.getItemStack().getItem() == silver.get()) {
                        return entry.attribute().equals(ArgentumAttributes.INVINCIBILITY_FRAMES);
                    }
                }
                return false;
            });
        }

        if(ModList.CAVERNSANDCHASMS.isLoaded()) {
            event.removeIf(entry -> {
                if(!OrevolutionConfig.MODCOMPAT.goldExperienceBoost.get()) {
                    List<Item> gold = List.of(
                            Items.GOLDEN_SWORD,
                            Items.GOLDEN_PICKAXE,
                            Items.GOLDEN_AXE,
                            Items.GOLDEN_SHOVEL,
                            Items.GOLDEN_HOE
                    );
                    for (Item item : gold) {
                        if (event.getItemStack().getItem() == item) {
                            return entry.attribute().equals(CCAttributes.EXPERIENCE_BOOST);
                        }
                    }
                }

                if(!OrevolutionConfig.MODCOMPAT.silverMagicDamage.get()) {
                    List<DeferredItem<Item>> silver = List.of(
                            CCItems.SILVER_SWORD,
                            CCItems.SILVER_PICKAXE,
                            CCItems.SILVER_AXE,
                            CCItems.SILVER_SHOVEL,
                            CCItems.SILVER_HOE
                    );
                    for (DeferredItem<Item> item : silver) {
                        if (event.getItemStack().getItem() == item.get()) {
                            return entry.attribute().equals(CCAttributes.MAGIC_DAMAGE);
                        }
                    }
                }

                if(!OrevolutionConfig.MODCOMPAT.silverMagicProtection.get()) {
                    List<DeferredItem<Item>> silver = List.of(
                            CCItems.SILVER_HELMET,
                            CCItems.SILVER_CHESTPLATE,
                            CCItems.SILVER_LEGGINGS,
                            CCItems.SILVER_BOOTS
                    );
                    for (DeferredItem<Item> item : silver) {
                        if (event.getItemStack().getItem() == item.get()) {
                            return entry.attribute().equals(CCAttributes.MAGIC_PROTECTION);
                        }
                    }
                }

                if(!OrevolutionConfig.MODCOMPAT.necromiumSlowness.get()) {
                    List<DeferredItem<Item>> necromium = List.of(
                            CCItems.NECROMIUM_SWORD,
                            CCItems.NECROMIUM_PICKAXE,
                            CCItems.NECROMIUM_AXE,
                            CCItems.NECROMIUM_SHOVEL,
                            CCItems.NECROMIUM_HOE
                    );
                    for (DeferredItem<Item> item : necromium) {
                        if (event.getItemStack().getItem() == item.get()) {
                            return entry.attribute().equals(CCAttributes.SLOWNESS_INFLICTION);
                        }
                    }
                }

                if(event.getItemStack().getItem() instanceof CopperArmorItem && !OrevolutionConfig.MODCOMPAT.slownessPerArmorPiece.get()) {
                    List<DeferredItem<Item>> copper = List.of(
                            CCItems.COPPER_HELMET,
                            CCItems.COPPER_CHESTPLATE,
                            CCItems.COPPER_LEGGINGS,
                            CCItems.COPPER_BOOTS
                    );
                    for (DeferredItem<Item> item : copper) {
                        if (event.getItemStack().getItem() == item.get()) {
                            return entry.attribute().equals(Attributes.MOVEMENT_SPEED);
                        }
                    }
                }

                if(event.getItemStack().getItem() instanceof SanguineArmorItem && !OrevolutionConfig.MODCOMPAT.lifestealPerArmorPiece.get())
                    return entry.attribute().equals(CCAttributes.LIFESTEAL);

                if(event.getItemStack().getItem() instanceof NecromiumArmorItem && !OrevolutionConfig.MODCOMPAT.slownessRetributionPerArmorPiece.get())
                    return entry.attribute().equals(CCAttributes.SLOWNESS_RETRIBUTION);

                return false;
            });
        }
    }

    private static final String AETHERSTEEL_ITEMS = "aethersteel_items";
    private static final String HAS_FULL_AETHERSTEEL_SET = "has_full_aethersteel_set";

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!OrevolutionConfig.POWERS.aethersteelKeepOnDeath.get()) return;
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        player.getPersistentData().putBoolean(
                HAS_FULL_AETHERSTEEL_SET,
                hasFullAethersteelSet(player)
        );
    }

    @SubscribeEvent
    public static void onDrops(LivingDropsEvent event) {
        if (!OrevolutionConfig.POWERS.aethersteelKeepOnDeath.get()) return;
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        boolean hasFullAethersteelSet = player.getPersistentData().getBoolean(
                HAS_FULL_AETHERSTEEL_SET
        );

        ListTag stored = new ListTag();
        Level level = player.level();

        Iterator<ItemEntity> iterator = event.getDrops().iterator();

        while (iterator.hasNext()) {
            ItemEntity itemEntity = iterator.next();
            ItemStack stack = itemEntity.getItem();

            if (!isAethersteel(stack)) continue;

            // Aethersteel armor is only protected when the player
            // had the complete set when they died.
            if (isAethersteelArmor(stack) && !hasFullAethersteelSet) {
                continue;
            }

            HolderLookup.Provider provider = level.registryAccess();
            CompoundTag itemTag = (CompoundTag) stack.save(provider);

            stored.add(itemTag);
            iterator.remove();
        }

        if (!stored.isEmpty()) {
            player.getPersistentData().put(AETHERSTEEL_ITEMS, stored);
        }

        player.getPersistentData().remove(HAS_FULL_AETHERSTEEL_SET);
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        if (!event.isWasDeath()) return;

        CompoundTag oldData = event.getOriginal().getPersistentData();

        if (oldData.contains(AETHERSTEEL_ITEMS)) {
            event.getEntity().getPersistentData().put(
                    AETHERSTEEL_ITEMS,
                    oldData.getList(AETHERSTEEL_ITEMS, Tag.TAG_COMPOUND)
            );
        }
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        ServerPlayer player = (ServerPlayer) event.getEntity();

        CompoundTag data = player.getPersistentData();

        if (!data.contains(AETHERSTEEL_ITEMS)) return;

        Level level = player.level();
        ListTag list = data.getList(AETHERSTEEL_ITEMS, Tag.TAG_COMPOUND);

        for (Tag tag : list) {
            HolderLookup.Provider provider = level.registryAccess();

            ItemStack stack = ItemStack.parseOptional(
                    provider,
                    (CompoundTag) tag
            );

            if (!player.addItem(stack)) {
                player.drop(stack, false);
            }
        }

        data.remove(AETHERSTEEL_ITEMS);
    }

    private static boolean hasFullAethersteelSet(Player player) {
        int armorPieces = 0;

        for (ItemStack stack : player.getInventory().items) {
            if (isAethersteelArmor(stack)) {
                armorPieces++;
            }
        }

        for (ItemStack stack : player.getInventory().armor) {
            if (isAethersteelArmor(stack)) {
                armorPieces++;
            }
        }

        return armorPieces >= 4;
    }

    private static boolean isAethersteelArmor(ItemStack stack) {
        return stack.getItem() instanceof ArmorItem armor
                && armor.getMaterial() == OrevolutionTiers.ArmorMaterials.AETHERSTEEL;
    }

    private static boolean isAethersteel(ItemStack stack) {
        return (stack.getItem() instanceof TieredItem tool
                && tool.getTier() == OrevolutionTiers.ToolTiers.AETHERSTEEL)
                || isAethersteelArmor(stack);
    }

    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        if(event.getRight().is(RegItems.TUNGSTEN_INGOT))
            event.setCost(event.getCost());
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if(event.getEntity().hasEffect(RegMobEffects.INVULNERABLE)) {
            event.setAmount(0);
            event.setCanceled(true);
        }
    }

    public static final DataMapType<Block, Corrode> CORRODIBLES = DataMapType.builder(
            lc("corrodibles"),
            Registries.BLOCK,
            Corrode.CODEC
    ).build();

    @SubscribeEvent
    private static void registerDataMapTypes(RegisterDataMapTypesEvent event) {
        event.register(CORRODIBLES);
    }

    @SubscribeEvent
    public static void registerPayloadHandlers(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToClient(
                AvoidDeathEffectPayload.TYPE,
                AvoidDeathEffectPayload.STREAM_CODEC,
                (d, s) -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    Level level = minecraft.level;
                    if (level == null) return;

                    Entity entity = level.getEntity(d.entityId());
                    if (entity == null) return;

                    level.playLocalSound(
                            entity.getX(),
                            entity.getY(),
                            entity.getZ(),
                            SoundEvents.ELDER_GUARDIAN_CURSE,
                            entity.getSoundSource(),
                            6F,
                            1.5F,
                            false
                    );

                    level.playLocalSound(
                            entity.getX(),
                            entity.getY(),
                            entity.getZ(),
                            SoundEvents.ELDER_GUARDIAN_HURT,
                            entity.getSoundSource(),
                            6F,
                            1.5F,
                            false
                    );
                }
        );
    }

        /*@SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        Camera camera = event.getCamera();

        if (!(camera.getEntity() instanceof Player player))
            return;

        if (camera.getFluidInCamera() != FogType.LAVA)
            return;

        if (!isWearingMyPRECIOUSTungstenArmor(player))
            return;

        MobEffectInstance fireRes = player.getEffect(MobEffects.FIRE_RESISTANCE);
        if (fireRes == null)
            return;

        float progress = Mth.clamp(fireRes.getDuration() / 900.0F, 0.0F, 1.0F);

        float near = Mth.lerp(1.0F - progress, -8.0F, 0.0F);
        float far = Mth.lerp(1.0F - progress, 48.0F, 5.0F);

        event.setNearPlaneDistance(near);
        event.setFarPlaneDistance(far);
        event.setCanceled(true);
    }

    private static boolean isWearingMyPRECIOUSTungstenArmor(Player player) {

        for (ItemStack stack : player.getArmorSlots()) {

            if (!(stack.getItem() instanceof ArmorItem armor))
                return false;

            if (armor.getMaterial() != OrevolutionTiers.ArmorMaterials.TUNGSTEN)
                return false;
        }

        return true;
    }*/

}
