package dev.abdelrahman.mineTrackerX.commands.sidecommands;

import dev.abdelrahman.mineTrackerX.MineTrackerX;
import dev.abdelrahman.mineTrackerX.data.PlayerStats;
import dev.abdelrahman.mineTrackerX.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.stream.Collectors;

public class ViewCommand {

    private final MineTrackerX plugin;

    public ViewCommand(MineTrackerX plugin) {
        this.plugin = plugin;
    }

    public boolean execute(CommandSender sender, String[] args) {
        if (!sender.hasPermission("minetracker.view")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission to use this command!");
            return true;
        }

        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /minetracker view <player>");
            return true;
        }

        String targetName = args[1];
        Player target = Bukkit.getPlayer(targetName);

        if (target == null) {
            // Try to find in offline players
            UUID targetUUID = findOfflinePlayerUUID(targetName);
            if (targetUUID == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }

            PlayerStats stats = plugin.getStorageManager().getAllPlayerStats().get(targetUUID);
            if (stats == null) {
                sender.sendMessage(ChatColor.RED + "No data found for player: " + targetName);
                return true;
            }

            displayStats(sender, stats);
        } else {
            PlayerStats stats = plugin.getStorageManager().getPlayerStats(target.getUniqueId(), target.getName());
            displayStats(sender, stats);
        }

        return true;
    }

    private UUID findOfflinePlayerUUID(String name) {
        for (PlayerStats stats : plugin.getStorageManager().getAllPlayerStats().values()) {
            if (stats.getPlayerName().equalsIgnoreCase(name)) {
                return stats.getPlayerUUID();
            }
        }
        return null;
    }

    private void displayStats(CommandSender sender, PlayerStats stats) {
        sender.sendMessage(ChatColor.GOLD + "========== Mining Statistics ==========");
        sender.sendMessage(ChatColor.YELLOW + "Player: " + ChatColor.WHITE + stats.getPlayerName());
        sender.sendMessage(ChatColor.YELLOW + "Total Blocks Broken: " + ChatColor.WHITE + Utils.formatNumber(stats.getTotalBlocksBroken()));
        sender.sendMessage("");

        if (stats.getBlocksBroken().isEmpty()) {
            sender.sendMessage(ChatColor.GRAY + "No blocks broken yet!");
        } else {
            sender.sendMessage(ChatColor.GOLD + "Top 10 Blocks Mined:");

            List<Map.Entry<Material, Integer>> topBlocks = stats.getBlocksBroken().entrySet().stream()
                    .sorted(Map.Entry.<Material, Integer>comparingByValue().reversed())
                    .limit(10)
                    .collect(Collectors.toList());

            int rank = 1;
            for (Map.Entry<Material, Integer> entry : topBlocks) {
                String blockName = Utils.formatMaterialName(entry.getKey());
                String count = Utils.formatNumber(entry.getValue());
                sender.sendMessage(ChatColor.GRAY + "" + rank + ". " + ChatColor.AQUA + blockName +
                        ChatColor.GRAY + " - " + ChatColor.WHITE + count);
                rank++;
            }
        }

        sender.sendMessage(ChatColor.GOLD + "======================================");
    }
}