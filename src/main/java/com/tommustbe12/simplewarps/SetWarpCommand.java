package com.tommustbe12.simplewarps.commands;

import com.tommustbe12.simplewarps.Simplewarps;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class SetWarpCommand implements CommandExecutor {

    private final Simplewarps plugin;

    public SetWarpCommand(Simplewarps plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Players only.");
            return true;
        }

        Player p = (Player) sender;

        if (!p.hasPermission("simplewarps.set")) {
            p.sendMessage("§cNo permission.");
            return true;
        }

        if (args.length != 1) {
            p.sendMessage("§cUsage: /setwarp <name>");
            return true;
        }

        String name = args[0].toLowerCase();
        plugin.getWarpManager().setWarp(name, p.getLocation());
        p.sendMessage("§aWarp §b" + name + " §aset!");

        return true;
    }
}
