package dev.vanillamine.scout;

import io.papermc.paper.enchantments.EnchantmentRarity;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.enchantments.EnchantmentTarget;
import org.bukkit.entity.EntityCategory;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ScoutEnchantment extends Enchantment {
    
    public ScoutEnchantment(NamespacedKey key) {
        super(key);
    }
    
    @Override
    public @NotNull Component displayName(int level) {
        Component name = Component.text("Scout", NamedTextColor.GRAY)
                .decoration(TextDecoration.ITALIC, false);
        
        if (level > 1) {
            name = name.append(Component.text(" " + toRoman(level), NamedTextColor.GRAY));
        }
        
        return name;
    }
    
    @Override
    public @NotNull String getName() {
        return "Scout";
    }
    
    @Override
    public int getMaxLevel() {
        return 3;
    }
    
    @Override
    public int getStartLevel() {
        return 1;
    }
    
    @Override
    public @NotNull EnchantmentTarget getItemTarget() {
        return EnchantmentTarget.TRIDENT;
    }
    
    @Override
    public boolean isTreasure() {
        return false;
    }
    
    @Override
    public boolean isCursed() {
        return false;
    }
    
    @Override
    public boolean conflictsWith(@NotNull Enchantment other) {
        return other.equals(Enchantment.RIPTIDE);
    }
    
    @Override
    public boolean canEnchantItem(@NotNull ItemStack item) {
        return item.getType() == Material.TRIDENT;
    }
    
    @Override
    public @NotNull String translationKey() {
        return "enchantment.vanillamine.scout";
    }
    
    @Override
    public @NotNull EnchantmentRarity getRarity() {
        return EnchantmentRarity.RARE;
    }
    
    @Override
    public float getDamageIncrease(int level, @NotNull EntityCategory entityCategory) {
        return 0;
    }
    
    @Override
    public @NotNull Set<EquipmentSlot> getActiveSlots() {
        return Set.of(EquipmentSlot.HAND, EquipmentSlot.OFF_HAND);
    }
    
    private String toRoman(int number) {
        return switch (number) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            default -> String.valueOf(number);
        };
    }
}
