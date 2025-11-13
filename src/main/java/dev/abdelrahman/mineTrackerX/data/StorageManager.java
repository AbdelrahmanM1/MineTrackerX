package dev.abdelrahman.mineTrackerX.data;

import dev.abdelrahman.mineTrackerX.MineTrackerX;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class StorageManager {

    private final MineTrackerX plugin;
    private final File dataFile;
    private FileConfiguration dataConfig;
    private final Map<UUID, PlayerStats> playerStatsMap;

    public StorageManager(MineTrackerX plugin) {
        this.plugin = plugin;
        this.dataFile = new File(plugin.getDataFolder(), "playerdata.yml");
        this.playerStatsMap = new HashMap<>();
    }

    public void loadData() {
        if (!dataFile.exists()) {
            plugin.getDataFolder().mkdirs();
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Could not create playerdata.yml!");
                e.printStackTrace();
            }
        }

        dataConfig = YamlConfiguration.loadConfiguration(dataFile);

        // Load all player stats
        if (dataConfig.contains("players")) {
            for (String key : dataConfig.getConfigurationSection("players").getKeys(false)) {
                try {
                    Map<String, Object> data = dataConfig.getConfigurationSection("players." + key).getValues(false);
                    PlayerStats stats = PlayerStats.deserialize(data);
                    playerStatsMap.put(stats.getPlayerUUID(), stats);
                } catch (Exception e) {
                    plugin.getLogger().warning("Failed to load data for player: " + key);
                }
            }
        }

        plugin.getLogger().info("Loaded data for " + playerStatsMap.size() + " players");
    }

    public void saveData() {
        dataConfig = new YamlConfiguration();

        for (PlayerStats stats : playerStatsMap.values()) {
            Map<String, Object> data = stats.serialize();
            String path = "players." + stats.getPlayerUUID().toString();

            for (Map.Entry<String, Object> entry : data.entrySet()) {
                dataConfig.set(path + "." + entry.getKey(), entry.getValue());
            }
        }

        try {
            dataConfig.save(dataFile);
            plugin.getLogger().info("Saved data for " + playerStatsMap.size() + " players");
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save playerdata.yml!");
            e.printStackTrace();
        }
    }

    public PlayerStats getPlayerStats(UUID uuid, String name) {
        return playerStatsMap.computeIfAbsent(uuid, k -> new PlayerStats(uuid, name));
    }

    public Map<UUID, PlayerStats> getAllPlayerStats() {
        return new HashMap<>(playerStatsMap);
    }

    public void resetPlayerStats(UUID uuid) {
        PlayerStats stats = playerStatsMap.get(uuid);
        if (stats != null) {
            stats.reset();
        }
    }

    public void resetAllStats() {
        playerStatsMap.values().forEach(PlayerStats::reset);
    }
}