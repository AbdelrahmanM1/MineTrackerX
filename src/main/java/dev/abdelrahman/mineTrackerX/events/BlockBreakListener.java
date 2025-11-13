package dev.abdelrahman.mineTrackerX.events;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import dev.abdelrahman.mineTrackerX.MineTrackerX;
import dev.abdelrahman.mineTrackerX.data.PlayerStats;

public class BlockBreakListener implements Listener {

    private final MineTrackerX plugin;

    public BlockBreakListener(MineTrackerX plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Material blockType = event.getBlock().getType();

        // track in survival mode
        if (player.getGameMode() != GameMode.SURVIVAL) {
            return;
        }

        // Track in Creative mode (for fun)
        if (player.getGameMode() != GameMode.CREATIVE){
            return;
        }


        // Get or create player stats
        PlayerStats stats = plugin.getStorageManager().getPlayerStats(
                player.getUniqueId(),
                player.getName()
        );

        // Increment the block count
        stats.incrementBlock(blockType);
    }
}