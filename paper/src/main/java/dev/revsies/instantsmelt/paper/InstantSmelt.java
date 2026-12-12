package dev.revsies.instantsmelt.paper;

import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;

import dev.revsies.instantsmelt.config.ReloadOutcome;
import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.metrics.BStats;
import dev.revsies.instantsmelt.paper.command.InstantSmeltCommand;
import dev.revsies.instantsmelt.paper.smelt.InfiniteFuelListener;
import dev.revsies.instantsmelt.smelt.FuelRatioListener;
import dev.revsies.instantsmelt.smelt.InstantCookListener;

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
        getServer().getPluginManager().registerEvents(new InfiniteFuelListener(store::settings), this);
        metrics = new BStats(this, "Paper", store::settings);
        LiteralCommandNode<CommandSourceStack> node = InstantSmeltCommand.create(store);
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> event.registrar().register(node, "InstantSmelt admin commands"));
    }

    @Override
    public void onDisable() {
        BStats current = metrics;
        if (current != null) current.shutdown();
    }
}
