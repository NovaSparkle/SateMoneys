package org.novasparkle.satemoneys.configuration;

import lombok.experimental.UtilityClass;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.EntityType;
import org.novasparkle.lunaspring.API.configuration.IConfig;
import org.novasparkle.satemoneys.SateMoneys;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@UtilityClass
public class ConfigManager {
    private final Map<EntityType, Double> mobRewards = new HashMap<>();
    private final IConfig config;

    static {
        config = new IConfig(SateMoneys.getInstance());
    }


    public static void sendMessage(CommandSender sender, String id, String... replacements) {
        config.sendMessage(sender, id, replacements);
    }

    public void loadMobRewards() {
        mobRewards.clear();

        ConfigurationSection rewardsSection = config.getSection("mobRewards");
        if (rewardsSection == null) {
            setDefaultRewards();
            return;
        }

        for (String mobKey : rewardsSection.getKeys(false)) {
            try {
                EntityType entityType = EntityType.valueOf(mobKey.toUpperCase());
                double reward = rewardsSection.getDouble(mobKey);
                mobRewards.put(entityType, reward);
            } catch (IllegalArgumentException e) {
                SateMoneys.getInstance().warning("Неверный моб в конфигурации: " + mobKey);
            }
        }
    }

    private void setDefaultRewards() {

        for (EntityType entityType : EntityType.values()) {
            if (entityType.isAlive() && !entityType.equals(EntityType.PLAYER) && !entityType.equals(EntityType.ARMOR_STAND)) {
                mobRewards.put(entityType, 1.0);
            }
        }

        // Сохраняем значения по умолчанию в конфиг
        saveDefaultRewards();
    }

    private void saveDefaultRewards() {
        for (Map.Entry<EntityType, Double> entry : mobRewards.entrySet()) {
            config.self().set("mobRewards." + entry.getKey().name(), entry.getValue());
        }
        SateMoneys.getInstance().saveConfig();
    }

    public double getRewardForMob(EntityType entityType) {
        return mobRewards.getOrDefault(entityType, 0.0);
    }

    public Map<EntityType, Double> getAllRewards() {
        return new HashMap<>(mobRewards);
    }

    public void reload() {
        config.reload(SateMoneys.getInstance());
        loadMobRewards();
    }
}
