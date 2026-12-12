package dev.revsies.instantsmelt.metrics;

import java.util.function.Supplier;

import org.bstats.bukkit.Metrics;
import org.bstats.charts.SimplePie;
import org.bukkit.plugin.java.JavaPlugin;

import dev.revsies.instantsmelt.config.Settings;

public final class BStats {
    private static final int SERVICE_ID = 36015;

    private final Metrics metrics;

    public BStats(JavaPlugin plugin, String jar, Supplier<Settings> settings) {
        metrics = new Metrics(plugin, SERVICE_ID);
        metrics.addCustomChart(new SimplePie("plugin_jar", () -> jar));
        metrics.addCustomChart(new SimplePie("cook_time", () -> Integer.toString(settings.get().cookTime())));
        metrics.addCustomChart(new SimplePie("keep_fuel_ratio", () -> Boolean.toString(settings.get().keepFuelRatio())));
        metrics.addCustomChart(new SimplePie("infinite_fuel", () -> Boolean.toString(settings.get().infiniteFuel())));
    }

    public void shutdown() {
        metrics.shutdown();
    }
}
