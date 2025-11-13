package dev.abdelrahman.mineTrackerX.commands;

import dev.abdelrahman.mineTrackerX.MineTrackerX;
import dev.abdelrahman.mineTrackerX.commands.sidecommands.ResetCommand;
import dev.abdelrahman.mineTrackerX.commands.sidecommands.StatsCommand;
import dev.abdelrahman.mineTrackerX.commands.sidecommands.ViewCommand;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MineTrackerCommand implements CommandExecutor, TabCompleter {

    private final MineTrackerX plugin;
    private final StatsCommand statsCommand;
    private final ViewCommand viewCommand;
    private final ResetCommand resetCommand;

    public MineTrackerCommand(MineTrackerX plugin) {
        this.plugin = plugin;
        this.statsCommand = new StatsCommand(plugin);
        this.viewCommand = new ViewCommand(plugin);
        this.resetCommand = new ResetCommand(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "stats":
                return statsCommand.execute(sender, args);

            case "view":
                return viewCommand.execute(sender, args);

            case "reset":
                return resetCommand.execute(sender, args);

            case "save":
                if (!sender.hasPermission("minetracker.save")) {
                    sender.sendMessage(ChatColor.RED + "You don't have permission to use this command!");
                    return true;
                }
                plugin.getStorageManager().saveData();
                sender.sendMessage(ChatColor.GREEN + "Data saved successfully!");
                return true;

            case "help":
                sendHelp(sender);
                return true;

            default:
                sender.sendMessage(ChatColor.RED + "Unknown subcommand. Use /minetracker help");
                return true;
        }
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(ChatColor.GOLD + "====== MineTrackerX Commands ======");
        sender.sendMessage(ChatColor.YELLOW + "/minetracker stats" + ChatColor.GRAY + " - View your mining statistics");
        sender.sendMessage(ChatColor.YELLOW + "/minetracker view <player>" + ChatColor.GRAY + " - View another player's stats");
        sender.sendMessage(ChatColor.YELLOW + "/minetracker reset" + ChatColor.GRAY + " - Reset your statistics");
        sender.sendMessage(ChatColor.YELLOW + "/minetracker reset <player>" + ChatColor.GRAY + " - Reset a player's stats (admin)");
        sender.sendMessage(ChatColor.YELLOW + "/minetracker save" + ChatColor.GRAY + " - Manually save data (admin)");
        sender.sendMessage(ChatColor.GOLD + "==================================");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            completions.addAll(Arrays.asList("stats", "view", "reset", "save", "help"));
        }

        return completions;
    }
}