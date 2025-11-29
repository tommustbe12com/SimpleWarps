package com.tommustbe12.simplewarps.gui;

import com.tommustbe12.simplewarps.Simplewarps;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.*;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.inventory.meta.ItemMeta;

public class WarpGUI implements Listener {

    private static Simplewarps plugin;

    public WarpGUI(Simplewarps plugin) {
        WarpGUI.plugin = plugin;
    }

    public static Inventory createGUI() {
        int size = 54;
        Inventory inv = Bukkit.createInventory(null, size, "§bWarps");

        for (String warp : plugin.getWarpManager().getWarps().keySet()) {
            ItemStack item = new ItemStack(Material.ENDER_PEARL);
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName("§a" + warp);
            item.setItemMeta(meta);
            inv.addItem(item);
        }

        return inv;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (e.getView().getTitle().equals("§bWarps")) {
            e.setCancelled(true);

            if (e.getCurrentItem() == null) return;
            if (!(e.getWhoClicked() instanceof Player)) return;

            Player p = (Player) e.getWhoClicked();

            String name = e.getCurrentItem().getItemMeta().getDisplayName().replace("§a", "");
            Location loc = plugin.getWarpManager().getWarp(name);

            if (loc != null) p.teleport(loc);
        }
    }
}
