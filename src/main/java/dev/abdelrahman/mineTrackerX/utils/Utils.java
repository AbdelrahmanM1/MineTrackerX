package dev.abdelrahman.mineTrackerX.utils;

import org.bukkit.Material;

import java.text.DecimalFormat;

public class Utils {

    private static final DecimalFormat NUMBER_FORMAT = new DecimalFormat("#,###");

    /**
     * Format a number with commas for readability
     * Example: 1000 -> "1,000"
     */
    public static String formatNumber(int number) {
        return NUMBER_FORMAT.format(number);
    }

    /**
     * Format a Material enum name to a readable string
     * Example: DIAMOND_ORE -> "Diamond Ore"
     */
    public static String formatMaterialName(Material material) {
        String name = material.name().replace('_', ' ');
        String[] words = name.split(" ");
        StringBuilder formatted = new StringBuilder();

        for (String word : words) {
            if (formatted.length() > 0) {
                formatted.append(" ");
            }
            formatted.append(word.charAt(0))
                    .append(word.substring(1).toLowerCase());
        }

        return formatted.toString();
    }

    /**
     * Format a player name with color
     */
    public static String formatPlayerName(String name) {
        return "§e" + name + "§r";
    }

    /**
     * Get a progress bar string
     * Example: getProgressBar(50, 100, 10) -> "[█████     ]"
     */
    public static String getProgressBar(int current, int max, int barLength) {
        if (max == 0) return "[" + " ".repeat(barLength) + "]";

        int filled = (int) ((double) current / max * barLength);
        int empty = barLength - filled;

        return "[" + "█".repeat(Math.max(0, filled)) + " ".repeat(Math.max(0, empty)) + "]";
    }

    /**
     * Format time in seconds to readable format
     * Example: 3661 -> "1h 1m 1s"
     */
    public static String formatTime(long seconds) {
        long hours = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        long secs = seconds % 60;

        StringBuilder result = new StringBuilder();
        if (hours > 0) result.append(hours).append("h ");
        if (minutes > 0) result.append(minutes).append("m ");
        if (secs > 0 || result.length() == 0) result.append(secs).append("s");

        return result.toString().trim();
    }
}