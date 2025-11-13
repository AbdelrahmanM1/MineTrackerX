package dev.abdelrahman.mineTrackerX.data;

import org.bukkit.Material;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerStats {

    private final UUID playerUUID;
    private final String playerName;
    private final Map<Material, Integer> blocksBroken;
    private int totalBlocksBroken;

    public PlayerStats(UUID playerUUID, String playerName) {
        this.playerUUID = playerUUID;
        this.playerName = playerName;
        this.blocksBroken = new HashMap<>();
        this.totalBlocksBroken = 0;
    }

    public void incrementBlock(Material material) {
        blocksBroken.put(material, blocksBroken.getOrDefault(material, 0) + 1);
        totalBlocksBroken++;
    }

    public int getBlockCount(Material material) {
        return blocksBroken.getOrDefault(material, 0);
    }

    public int getTotalBlocksBroken() {
        return totalBlocksBroken;
    }

    public Map<Material, Integer> getBlocksBroken() {
        return new HashMap<>(blocksBroken);
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void reset() {
        blocksBroken.clear();
        totalBlocksBroken = 0;
    }

    public Map<String, Object> serialize() {
        Map<String, Object> data = new HashMap<>();
        data.put("uuid", playerUUID.toString());
        data.put("name", playerName);
        data.put("total", totalBlocksBroken);

        Map<String, Integer> blocks = new HashMap<>();
        for (Map.Entry<Material, Integer> entry : blocksBroken.entrySet()) {
            blocks.put(entry.getKey().name(), entry.getValue());
        }
        data.put("blocks", blocks);

        return data;
    }

    @SuppressWarnings("unchecked")
    public static PlayerStats deserialize(Map<String, Object> data) {
        UUID uuid = UUID.fromString((String) data.get("uuid"));
        String name = (String) data.get("name");
        PlayerStats stats = new PlayerStats(uuid, name);

        stats.totalBlocksBroken = ((Number) data.get("total")).intValue();

        Map<String, Integer> blocks = (Map<String, Integer>) data.get("blocks");
        for (Map.Entry<String, Integer> entry : blocks.entrySet()) {
            try {
                Material material = Material.valueOf(entry.getKey());
                stats.blocksBroken.put(material, entry.getValue());
            } catch (IllegalArgumentException e) {
                // Skip invalid materials
            }
        }

        return stats;
    }
}