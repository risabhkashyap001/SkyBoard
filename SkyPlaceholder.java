package com.buddy.skyboard.placeholders;

import com.buddy.skyboard.SkyBoard;
import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;

public class SkyPlaceholder {

    private final SkyBoard plugin;

    public SkyPlaceholder(SkyBoard plugin) {
        this.plugin = plugin;
    }

    public void register() {
        plugin.getLogger().info("SkyPlaceholder system ready with stats + ping + TPS.");
    }

    public static String apply(Player player, String text) {

        // Player Stats
        int kills = player.getStatistic(Statistic.PLAYER_KILLS);
        int deaths = player.getStatistic(Statistic.DEATHS);
        double kd = deaths == 0 ? kills : (double) kills / deaths;

        int blocksBroken = player.getStatistic(Statistic.MINE_BLOCK);
        int blocksPlaced = player.getStatistic(Statistic.USE_ITEM);

        // Ping (1.20+ uses this)
        int ping = player.getPing();

        // TPS values
        double[] tps = Bukkit.getServer().getTPS();
        String tps1 = String.format("%.2f", tps[0]);
        String tps5 = String.format("%.2f", tps[1]);
        String tps15 = String.format("%.2f", tps[2]);

        // Replace placeholders
        return text
                .replace("%player%", player.getName())
                .replace("%health%", String.valueOf((int) player.getHealth()))
                .replace("%world%", player.getWorld().getName())
                .replace("%online%", String.valueOf(player.getServer().getOnlinePlayers().size()))

                // Player stats
                .replace("%kills%", String.valueOf(kills))
                .replace("%deaths%", String.valueOf(deaths))
                .replace("%kd%", String.format("%.2f", kd))
                .replace("%food%", String.valueOf(player.getFoodLevel()))
                .replace("%xp%", String.valueOf(player.getLevel()))

                // Block stats
                .replace("%blocks_broken%", String.valueOf(blocksBroken))
                .replace("%blocks_placed%", String.valueOf(blocksPlaced))

                // Ping
                .replace("%ping%", String.valueOf(ping))

                // TPS
                .replace("%tps_1%", tps1)
                .replace("%tps_5%", tps5)
                .replace("%tps_15%", tps15);
    }
}