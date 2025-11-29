package com.tommustbe12.simplewarps.commands;

import com.tommustbe12.simplewarps.Simplewarps;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class DelWarpCommand implements CommandExecutor {

    private final Simplewarps plugin;

    public DelWarpCommand(Simplewarps plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Players only.");
            return true;
        }

        Player p = (Player) sender;

        if (!p.hasPermission("simplewarps.delete")) {
            p.sendMessage("§cNo permission.");
            return true;
        }

        if (args.length != 1) {
            p.sendMessage("§cUsage: /delwarp <name>");
            return true;
        }

        String name = args[0].toLowerCase();

        if (!plugin.getWarpManager().exists(name)) {
            p.sendMessage("§cWarp does not exist.");
            return true;
        }

        plugin.getWarpManager().deleteWarp(name);
        p.sendMessage("§aDeleted warp §b" + name + "§a.");

        return true;
    }
}
