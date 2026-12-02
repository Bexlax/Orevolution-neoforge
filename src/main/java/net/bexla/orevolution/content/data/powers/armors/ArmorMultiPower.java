package net.bexla.orevolution.content.data.powers.armors;

import net.bexla.orevolution.content.interfaces.IArmorPower;
import net.bexla.orevolution.content.interfaces.IConditional;
import net.bexla.orevolution.content.types.power.armor.OrevolutionArmorPower;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class ArmorMultiPower extends OrevolutionArmorPower {
    private final List<IArmorPower> powers;

    public ArmorMultiPower(List<IArmorPower> powers) {
        super("", IConditional.always());
        this.powers = powers;
    }

    @Override
    public List<Component> appendTooltip(ItemStack stack, Level level, List<Component> lines) {
        List<Component> tips = new ArrayList<>();
        if(Screen.hasAltDown()) {
            for (int i = 0; i < this.powers.size(); i++) {
                IArmorPower p = this.powers.get(i);
                List<Component> powerTips = p.appendTooltip(stack, level, lines);

                if(i != this.powers.size() - 1) {
                    powerTips.addLast(Component.empty());
                }

                tips.addAll(powerTips);
            }
        }
        else {
            tips.add(Component.translatable("power.orevolution.press_key_power", Component.translatable("key.keyboard.left.alt").getString()).withStyle(ChatFormatting.DARK_GRAY));
        }
        return tips;
    }

    public void onTickWhileWorn(ItemStack helmet, LivingEntity wearer, EquipmentSlot slot) {
        for(IArmorPower p : this.powers) {
            p.onTickWhileWorn(helmet, wearer, slot);
        }
    }

    public float onDamaged(LivingEntity wearer, DamageSource source, float amount) {
        float def = super.onDamaged(wearer, source, amount);
        for(IArmorPower p : this.powers) {
            float dam = p.onDamaged(wearer, source, amount);
            if(dam == def) continue;

            return p.onDamaged(wearer, source, amount);
        }
        return def;
    }

    @Override
    public void onAttackTarget(LivingEntity wearer, LivingEntity target) {
        for(IArmorPower p : this.powers) {
            p.onAttackTarget(wearer, target);
        }
    }

    @Override
    public boolean onDeath(LivingEntity wearer, DamageSource source) {
        for(IArmorPower p : this.powers) {
            if(!p.onDeath(wearer, source)) continue;

            return p.onDeath(wearer, source);
        }
        return false;
    }

    @Override
    public float onIncodingDamage(LivingEntity wearer, DamageSource source, float amount) {
        for(IArmorPower p : this.powers) {
            float dam = p.onIncodingDamage(wearer, source, amount);
            if(dam == amount) continue;

            return p.onDamaged(wearer, source, amount);
        }
        return amount;
    }

    @Override
    public boolean onFall(LivingEntity wearer, float distance, float damageMultiplier) {
        for(IArmorPower p : this.powers) {
            return p.onFall(wearer, distance, damageMultiplier);
        }
        return false;
    }

    @Override
    public void onKnockback(LivingEntity wearer, float strength, double ratioX, double ratioZ) {
        for(IArmorPower p : this.powers) {
            p.onKnockback(wearer, strength, ratioX, ratioZ);
        }
    }

    @Override
    public void onEquip(LivingEntity wearer) {
        for(IArmorPower p : this.powers) {
            p.onEquip(wearer);
        }
    }

    @Override
    public void onUnequip(LivingEntity wearer) {
        for(IArmorPower p : this.powers) {
            p.onUnequip(wearer);
        }
    }
}
