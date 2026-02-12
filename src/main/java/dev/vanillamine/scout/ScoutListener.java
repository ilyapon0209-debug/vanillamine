package dev.vanillamine.scout;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.entity.Trident;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ScoutListener implements Listener {
    
    private final ScoutPlugin plugin;
    private final Map<UUID, TridentData> activeTridents = new HashMap<>();
    
    public ScoutListener(ScoutPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onTridentThrow(ProjectileLaunchEvent event) {
        if (!(event.getEntity() instanceof Trident trident)) return;
        if (!(trident.getShooter() instanceof Player player)) return;
        
        ItemStack item = trident.getItem();
        if (item == null || !item.hasItemMeta()) return;
        
        int scoutLevel = item.getEnchantmentLevel(plugin.getScoutEnchantment());
        if (scoutLevel <= 0) return;
        
        // Check permission
        if (!player.hasPermission("scout.use")) {
            return;
        }
        
        // Store trident data and start pulling task
        TridentData data = new TridentData(player, trident, scoutLevel);
        activeTridents.put(trident.getUniqueId(), data);
        
        // Start the pulling task
        int taskId = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            if (!trident.isValid() || trident.isDead() || !player.isOnline()) {
                activeTridents.remove(trident.getUniqueId());
                return;
            }
            
            // Pull player towards trident
            Vector direction = trident.getLocation().toVector().subtract(player.getLocation().toVector());
            double distance = direction.length();
            
            if (distance > 1.0) {
                // Normalize and apply pull force based on enchantment level
                direction.normalize();
                double pullStrength = 0.3 + (scoutLevel * 0.15); // Level 1: 0.45, Level 2: 0.6, Level 3: 0.75
                direction.multiply(pullStrength);
                
                // Apply velocity to player
                Vector currentVelocity = player.getVelocity();
                player.setVelocity(currentVelocity.add(direction));
            }
            
            // Check if trident is on ground or hit something
            if (trident.isOnGround() || trident.isInBlock()) {
                activeTridents.remove(trident.getUniqueId());
            }
            
        }, 0L, 1L).getTaskId();
        
        data.setTaskId(taskId);
        
        // Cleanup after 10 seconds
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            TridentData removed = activeTridents.remove(trident.getUniqueId());
            if (removed != null) {
                Bukkit.getScheduler().cancelTask(removed.getTaskId());
            }
        }, 200L);
    }
    
    private static class TridentData {
        private final Player player;
        private final Trident trident;
        private final int level;
        private int taskId;
        
        public TridentData(Player player, Trident trident, int level) {
            this.player = player;
            this.trident = trident;
            this.level = level;
        }
        
        public Player getPlayer() {
            return player;
        }
        
        public Trident getTrident() {
            return trident;
        }
        
        public int getLevel() {
            return level;
        }
        
        public int getTaskId() {
            return taskId;
        }
        
        public void setTaskId(int taskId) {
            this.taskId = taskId;
        }
    }
}
