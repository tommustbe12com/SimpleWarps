package com.tommustbe12.simplewarps.commands;

import com.tommustbe12.simplewarps.Simplewarps;
import com.tommustbe12.simplewarps.gui.WarpGUI;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class WarpCommand implements CommandExecutor {

    private final Simplewarps plugin;

    public WarpCommand(Simplewarps plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Players only.");
            return true;
        }

        Player p = (Player) sender;

        if (!p.hasPermission("simplewarps.use")) {
            p.sendMessage("§cNo permission.");
            return true;
        }

        // GUI warp menu
        if (args.length == 0) {
            p.openInventory(WarpGUI.createGUI());
            return true;
        }

        String name = args[0].toLowerCase();
        Location loc = plugin.getWarpManager().getWarp(name);

        if (loc == null) {
            p.sendMessage("§cWarp not found.");
            return true;
        }

        // teleport
        p.teleport(loc);

        // Particle toggle
        if (plugin.getConfig().getBoolean("particles", true)) {
            loc.getWorld().spawnParticle(Particle.PORTAL, loc, 60, 1, 1, 1);
        }

        // Message toggle
        if (plugin.getConfig().getBoolean("messages", true)) {
            p.sendMessage("§aWarped to §b" + name + "§a!");
        }

        return true;
    }
}
