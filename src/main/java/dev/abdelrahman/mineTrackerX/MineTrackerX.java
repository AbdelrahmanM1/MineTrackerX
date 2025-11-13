package dev.abdelrahman.mineTrackerX;

import dev.abdelrahman.mineTrackerX.commands.MineTrackerCommand;
import dev.abdelrahman.mineTrackerX.data.StorageManager;
import dev.abdelrahman.mineTrackerX.events.BlockBreakListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class MineTrackerX extends JavaPlugin {

    private static MineTrackerX instance;
    private StorageManager storageManager;

    @Override
    public void onEnable() {
        instance = this;

        // Initialize storage
        storageManager = new StorageManager(this);
        storageManager.loadData();

        getLogger().info("MineTrackerX Enabled! — Made by 3bdoabk");

        register_commands();
        register_listener();
    }

    @Override
    public void onDisable() {
        // Save all data before shutdown
        if (storageManager != null) {
            storageManager.saveData();
        }

        getLogger().info("MineTrackerX Disabled! — Made by 3bdoabk");
    }

    public void register_listener(){
        getServer().getPluginManager().registerEvents(new BlockBreakListener(this), this);
    }

    public void register_commands(){
        getCommand("minetracker").setExecutor(new MineTrackerCommand(this));
    }

    public static MineTrackerX getInstance() {
        return instance;
    }

    public StorageManager getStorageManager() {
        return storageManager;
    }
}