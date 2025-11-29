package com.tommustbe12.simplewarps;

import com.tommustbe12.simplewarps.commands.DelWarpCommand;
import com.tommustbe12.simplewarps.commands.SetWarpCommand;
import com.tommustbe12.simplewarps.commands.WarpCommand;
import com.tommustbe12.simplewarps.data.WarpManager;
import com.tommustbe12.simplewarps.gui.WarpGUI;
import org.bukkit.plugin.java.JavaPlugin;

public final class Simplewarps extends JavaPlugin {

    private static Simplewarps instance;
    private WarpManager warpManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        warpManager = new WarpManager(this);

        // Register commands
        getCommand("warp").setExecutor(new WarpCommand(this));
        getCommand("setwarp").setExecutor(new SetWarpCommand(this));
        getCommand("delwarp").setExecutor(new DelWarpCommand(this));

        // Register GUI listener
        getServer().getPluginManager().registerEvents(new WarpGUI(this), this);

        getLogger().info("SimpleWarps enabled!");
    }

    @Override
    public void onDisable() {
        warpManager.saveWarps();
        getLogger().info("SimpleWarps disabled!");
    }

    public static Simplewarps getInstance() {
        return instance;
    }

    public WarpManager getWarpManager() {
        return warpManager;
    }
}
