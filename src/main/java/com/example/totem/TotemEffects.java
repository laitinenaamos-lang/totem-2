package com.example.totem;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/** Gives Resistance I to anyone holding a Totem of Life in the main or off hand, even while it recharges. */
public final class TotemEffects implements Runnable {
    public static final int DURATION_TICKS = 40; // 2 seconds, refreshed every run

    private final TotemItem totem;

    public TotemEffects(TotemItem totem) {
        this.totem = totem;
    }

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            PlayerInventory inv = player.getInventory();
            ItemStack main = inv.getItemInMainHand();
            ItemStack off = inv.getItemInOffHand();
            if (!totem.isTotemOfLife(main) && !totem.isTotemOfLife(off)) {
                continue;
            }
            player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, DURATION_TICKS, 0, false, false, true));
        }
    }
}
