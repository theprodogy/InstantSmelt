package dev.revsies.instantsmelt.spigot;

import java.util.Objects;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;

import dev.revsies.instantsmelt.config.ReloadOutcome;
import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.metrics.BStats;
import dev.revsies.instantsmelt.smelt.FuelRatioListener;
import dev.revsies.instantsmelt.smelt.InstantCookListener;
import dev.revsies.instantsmelt.spigot.command.InstantSmeltCommand;

public final class InstantSmelt extends JavaPlugin {
    private @Nullable BStats metrics;

    @Override
    public void onEnable() {
        SettingsStore store = new SettingsStore(getDataFolder().toPath(), getLogger(), this::getResource);
        ReloadOutcome outcome = store.reload();
        if (!outcome.success()) {
            getLogger().severe("Could not load the config, disabling: " + outcome.error());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getServer().getPluginManager().registerEvents(new InstantCookListener(store::settings), this);
        getServer().getPluginManager().registerEvents(new FuelRatioListener(store::settings), this);
        if (store.settings().infiniteFuel()) getLogger().warning("infinite_fuel needs the Paper jar, Spigot has no API for it");
        metrics = new BStats(this, "Spigot", store::settings);
        PluginCommand command = Objects.requireNonNull(getCommand("instantsmelt"), "instantsmelt command missing from plugin.yml");
        InstantSmeltCommand executor = new InstantSmeltCommand(store);
        command.setExecutor(executor);
        command.setTabCompleter(executor);
    }

    @Override
    public void onDisable() {
        BStats current = metrics;
        if (current != null) current.shutdown();
    }
}
