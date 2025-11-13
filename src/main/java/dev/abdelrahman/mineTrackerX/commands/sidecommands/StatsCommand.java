package dev.abdelrahman.mineTrackerX.commands.sidecommands;

import dev.abdelrahman.mineTrackerX.MineTrackerX;
import dev.abdelrahman.mineTrackerX.data.PlayerStats;
import dev.abdelrahman.mineTrackerX.utils.Utils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.stream.Collectors;

public class StatsCommand {

    private final MineTrackerX plugin;

    public StatsCommand(MineTrackerX plugin) {
        this.plugin = plugin;
    }

    public boolean execute(CommandSender sender, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "This command can only be used by players!");
            return true;
        }

        Player player = (Player) sender;
        PlayerStats stats = plugin.getStorageManager().getPlayerStats(player.getUniqueId(), player.getName());

        displayStats(sender, stats);
        return true;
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

            // Sort blocks by count (descending) and take top 10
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