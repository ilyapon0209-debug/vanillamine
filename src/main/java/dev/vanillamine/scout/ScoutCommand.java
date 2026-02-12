package dev.vanillamine.scout;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

public class ScoutCommand implements CommandExecutor {
    
    private final ScoutPlugin plugin;
    
    public ScoutCommand(ScoutPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }
        
        if (!player.hasPermission("scout.command")) {
            player.sendMessage(Component.text("You don't have permission to use this command!", NamedTextColor.RED));
            return true;
        }
        
        int level = 1;
        if (args.length > 0) {
            try {
                level = Integer.parseInt(args[0]);
                if (level < 1 || level > plugin.getScoutEnchantment().getMaxLevel()) {
                    player.sendMessage(Component.text("Level must be between 1 and " + 
                            plugin.getScoutEnchantment().getMaxLevel(), NamedTextColor.RED));
                    return true;
                }
            } catch (NumberFormatException e) {
                player.sendMessage(Component.text("Invalid level! Use a number between 1 and " + 
                        plugin.getScoutEnchantment().getMaxLevel(), NamedTextColor.RED));
                return true;
            }
        }
        
        ItemStack trident = new ItemStack(Material.TRIDENT);
        ItemMeta meta = trident.getItemMeta();
        meta.addEnchant(plugin.getScoutEnchantment(), level, true);
        trident.setItemMeta(meta);
        
        player.getInventory().addItem(trident);
        player.sendMessage(Component.text("You have been given a trident with Scout " + level + "!", NamedTextColor.GREEN));
        
        return true;
    }
}
