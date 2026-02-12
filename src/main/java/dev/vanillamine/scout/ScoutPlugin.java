package dev.vanillamine.scout;

import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.plugin.java.JavaPlugin;

public class ScoutPlugin extends JavaPlugin {
    
    private static ScoutPlugin instance;
    private NamespacedKey scoutKey;
    private ScoutEnchantment scoutEnchantment;
    
    @Override
    public void onEnable() {
        instance = this;
        
        // Register the custom enchantment
        scoutKey = new NamespacedKey(this, "scout");
        scoutEnchantment = new ScoutEnchantment(scoutKey);
        
        try {
            if (Enchantment.getByKey(scoutKey) == null) {
                java.lang.reflect.Field acceptingNew = Enchantment.class.getDeclaredField("acceptingNew");
                acceptingNew.setAccessible(true);
                acceptingNew.set(null, true);
                Enchantment.registerEnchantment(scoutEnchantment);
                acceptingNew.set(null, false);
            }
        } catch (Exception e) {
            getLogger().severe("Failed to register Scout enchantment: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new ScoutListener(this), this);
        
        // Register command
        getCommand("scout").setExecutor(new ScoutCommand(this));
        
        getLogger().info("Scout Enchantment plugin enabled!");
    }
    
    @Override
    public void onDisable() {
        getLogger().info("Scout Enchantment plugin disabled!");
    }
    
    public static ScoutPlugin getInstance() {
        return instance;
    }
    
    public NamespacedKey getScoutKey() {
        return scoutKey;
    }
    
    public ScoutEnchantment getScoutEnchantment() {
        return scoutEnchantment;
    }
}
