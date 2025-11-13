package dev.abdelrahman.mineTrackerX.commands.sidecommands;

import dev.abdelrahman.mineTrackerX.MineTrackerX;
import dev.abdelrahman.mineTrackerX.data.PlayerStats;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class ResetCommand {

    private final MineTrackerX plugin;

    public ResetCommand(MineTrackerX plugin) {
        this.plugin = plugin;
    }

    public boolean execute(CommandSender sender, String[] args) {
        // Reset own stats
        if (args.length == 1) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "Console must specify a player name!");
                return true;
            }

            Player player = (Player) sender;
            plugin.getStorageManager().resetPlayerStats(player.getUniqueId());
            sender.sendMessage(ChatColor.GREEN + "Your mining statistics have been reset!");
            return true;
        }

        // Reset another player's stats (requires permission)
        if (args.length >= 2) {
            if (!sender.hasPermission("minetracker.reset.others")) {
                sender.sendMessage(ChatColor.RED + "You don't have permission to reset other players' stats!");
                return true;
            }

            String targetName = args[1];

            // Check if it's "all" to reset everyone
            if (targetName.equalsIgnoreCase("all")) {
                if (!sender.hasPermission("minetracker.reset.all")) {
                    sender.sendMessage(ChatColor.RED + "You don't have permission to reset all stats!");
                    return true;
                }

                plugin.getStorageManager().resetAllStats();
                sender.sendMessage(ChatColor.GREEN + "All player statistics have been reset!");
                return true;
            }

            // Reset specific player
            Player target = Bukkit.getPlayer(targetName);
            UUID targetUUID = null;

            if (target != null) {
                targetUUID = target.getUniqueId();
            } else {
                // Try to find offline player
                targetUUID = findOfflinePlayerUUID(targetName);
            }

            if (targetUUID == null) {
                sender.sendMessage(ChatColor.RED + "Player not found: " + targetName);
                return true;
            }

            plugin.getStorageManager().resetPlayerStats(targetUUID);
            sender.sendMessage(ChatColor.GREEN + "Reset statistics for player: " + targetName);

            // Notify target player if online
            if (target != null) {
                target.sendMessage(ChatColor.YELLOW + "Your mining statistics have been reset by an administrator.");
            }

            return true;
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
}