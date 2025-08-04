package mczju.shearBrilliance;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.advancement.Advancement;
import org.bukkit.advancement.AdvancementProgress;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class ShearBrilliance extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        // 注册事件监听器
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("ShearBrilliance plugin enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("ShearBrilliance plugin disabled!");
    }

    @EventHandler
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        
        // 检查玩家是否使用剪刀
        if (item.getType() != Material.SHEARS) {
            return;
        }
        
        // 检查目标是否为狼
        if (!(event.getRightClicked() instanceof Wolf)) {
            return;
        }
        
        Wolf wolf = (Wolf) event.getRightClicked();
        
        // 检查狼是否被玩家驯服
        if (!wolf.isTamed() || !player.equals(wolf.getOwner())) {
            return;
        }
        
        // 检查狼是否装备了狼铠
        if (!hasWolfArmor(wolf)) {
            return;
        }
        
        // 触发"华丽一剪"成就
        grantShearBrillianceAdvancement(player);
    }
    
    private boolean hasWolfArmor(Wolf wolf) {
        try {
            Class<?> craftWolfClass = wolf.getClass();
            
            if (craftWolfClass.getName().contains("CraftWolf")) {
                Object handle = craftWolfClass.getMethod("getHandle").invoke(wolf);
                Class<?> entityWolfClass = handle.getClass();
                
                // 使用正确的方法名检测狼铠
                try {
                    // 方法1: 检查是否穿着身体护甲
                    java.lang.reflect.Method isWearingMethod = entityWolfClass.getMethod("isWearingBodyArmor");
                    Boolean isWearing = (Boolean) isWearingMethod.invoke(handle);
                    if (isWearing != null && isWearing) {
                        return true;
                    }
                } catch (NoSuchMethodException e) {
                    // 忽略方法不存在的情况
                }
                
                try {
                    // 方法2: 获取身体护甲物品
                    java.lang.reflect.Method getArmorMethod = entityWolfClass.getMethod("getBodyArmorItem");
                    Object armorItem = getArmorMethod.invoke(handle);
                    
                    // 检查物品是否为空气（表示没有装备狼铠）
                    if (armorItem != null) {
                        // 获取物品的ID或名称
                        try {
                            java.lang.reflect.Method getItemMethod = armorItem.getClass().getMethod("getItem");
                            Object item = getItemMethod.invoke(armorItem);
                            if (item != null) {
                                java.lang.reflect.Method getRegistryNameMethod = item.getClass().getMethod("getRegistryName");
                                Object registryName = getRegistryNameMethod.invoke(item);
                                
                                // 如果物品ID不是空气，则表示装备了狼铠
                                if (registryName != null && !registryName.toString().equals("minecraft:air")) {
                                    return true;
                                }
                            }
                        } catch (Exception e) {
                            // 忽略获取物品信息的异常
                        }
                    }
                } catch (NoSuchMethodException e) {
                    // 忽略方法不存在的情况
                }
            }
            
            return false;
        } catch (Exception e) {
            getLogger().severe("Error checking wolf armor: " + e.getMessage());
            return false;
        }
    }
    
    private void grantShearBrillianceAdvancement(Player player) {
        try {
            // 获取"华丽一剪"成就
            NamespacedKey advancementKey = new NamespacedKey("minecraft", "husbandry/remove_wolf_armor");
            Advancement advancement = Bukkit.getAdvancement(advancementKey);
            
            if (advancement != null) {
                AdvancementProgress progress = player.getAdvancementProgress(advancement);
                
                // 如果成就还没有完成，则授予成就
                if (!progress.isDone()) {
                    // 手动触发成就
                    for (String criteria : advancement.getCriteria()) {
                        progress.awardCriteria(criteria);
                    }
                }
            }
        } catch (Exception e) {
            getLogger().severe("Error triggering advancement: " + e.getMessage());
        }
    }
}
