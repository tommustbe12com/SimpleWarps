package com.tommustbe12.simplewarps.data;

import com.tommustbe12.simplewarps.Simplewarps;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.Map;

public class WarpManager {

    private final Simplewarps plugin;
    private final Map<String, Location> warps = new HashMap<>();

    public WarpManager(Simplewarps plugin) {
        this.plugin = plugin;
        loadWarps();
    }

    public void loadWarps() {
        warps.clear();
        ConfigurationSection sec = plugin.getConfig().getConfigurationSection("warps");
        if (sec == null) return;

        for (String name : sec.getKeys(false)) {
            ConfigurationSection w = sec.getConfigurationSection(name);
            Location loc = new Location(
                    Bukkit.getWorld(w.getString("world")),
                    w.getDouble("x"),
                    w.getDouble("y"),
                    w.getDouble("z"),
                    (float) w.getDouble("yaw"),
                    (float) w.getDouble("pitch")
            );
            warps.put(name.toLowerCase(), loc);
        }
    }

    public void saveWarps() {
        plugin.getConfig().set("warps", null);
        for (String name : warps.keySet()) {
            Location loc = warps.get(name);
            String base = "warps." + name;
            plugin.getConfig().set(base + ".world", loc.getWorld().getName());
            plugin.getConfig().set(base + ".x", loc.getX());
            plugin.getConfig().set(base + ".y", loc.getY());
            plugin.getConfig().set(base + ".z", loc.getZ());
            plugin.getConfig().set(base + ".yaw", loc.getYaw());
            plugin.getConfig().set(base + ".pitch", loc.getPitch());
        }
        plugin.saveConfig();
    }

    public Map<String, Location> getWarps() {
        return warps;
    }

    public boolean exists(String name) {
        return warps.containsKey(name.toLowerCase());
    }

    public Location getWarp(String name) {
        return warps.get(name.toLowerCase());
    }

    public void setWarp(String name, Location loc) {
        warps.put(name.toLowerCase(), loc);
        saveWarps();
    }

    public void deleteWarp(String name) {
        warps.remove(name.toLowerCase());
        saveWarps();
    }
}
