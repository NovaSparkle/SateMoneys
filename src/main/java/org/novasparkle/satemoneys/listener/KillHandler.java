package org.novasparkle.satemoneys.listener;

import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.novasparkle.lunaspring.API.util.service.managers.VaultManager;
import org.novasparkle.satemoneys.configuration.ConfigManager;

public class KillHandler implements Listener {


    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        Entity entity = event.getEntity();
        Player killer = event.getEntity().getKiller();

        if (killer != null && isRewardableMob(entity.getType())) {
            this.handleMobKill(killer, entity.getType());
        }
    }

    private boolean isRewardableMob(EntityType entityType) {
        return entityType != EntityType.PLAYER &&
                entityType.isAlive() &&
                entityType != EntityType.ARMOR_STAND;
    }

    private void handleMobKill(Player player, EntityType entityType) {
        double reward = ConfigManager.getRewardForMob(entityType);

        if (reward > 0) {
            VaultManager.deposit(player, reward);
            ConfigManager.sendMessage(player, "giveMoney", "amount-%-" + reward);
        }
    }
}
