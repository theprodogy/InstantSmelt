package dev.revsies.instantsmelt;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.function.Supplier;

import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;

import dev.revsies.instantsmelt.config.ConfigFiles;
import dev.revsies.instantsmelt.config.ReloadOutcome;
import dev.revsies.instantsmelt.config.Settings;
import dev.revsies.instantsmelt.config.SettingsLoader;
import dev.revsies.instantsmelt.command.InstantSmeltCommand;
import dev.revsies.instantsmelt.smelt.FuelRatioListener;
import dev.revsies.instantsmelt.smelt.InstantCookListener;

public final class InstantSmelt extends JavaPlugin {
    private static final List<String> FILES = List.of("config.yml", "messages.yml");
    private volatile SettingsLoader.@Nullable Result state;

    @Override
    public void onEnable() {
        ReloadOutcome outcome = reloadAll();
        if (!outcome.success()) {
            getLogger().severe("Could not load the config, disabling: " + outcome.error());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        Supplier<Settings> settings = this::settings;
        getServer().getPluginManager().registerEvents(new InstantCookListener(settings), this);
        getServer().getPluginManager().registerEvents(new FuelRatioListener(settings), this);
        LiteralCommandNode<CommandSourceStack> node = InstantSmeltCommand.create(this);
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> event.registrar().register(node, "InstantSmelt admin commands"));
    }

    public Settings settings() {
        SettingsLoader.Result current = state;
        if (current == null) throw new IllegalStateException("InstantSmelt is not loaded");
        return current.settings();
    }

    public ReloadOutcome reloadAll() {
        long start = System.nanoTime();
        try {
            Path folder = getDataFolder().toPath();
            Files.createDirectories(folder);
            List<String> warnings = new ArrayList<>();
            for (String name : FILES) warnings.addAll(ConfigFiles.prepare(folder, name, template(name)));
            SettingsLoader.Result next = read(folder);
            warnings.addAll(next.warnings());
            state = next;
            warnings.forEach(getLogger()::warning);
            return ReloadOutcome.ok((System.nanoTime() - start) / 1_000_000L, warnings);
        } catch (IOException | InvalidConfigurationException e) {
            getLogger().log(Level.WARNING, "Reload failed, keeping old settings", e);
            return ReloadOutcome.failed(String.valueOf(e.getMessage()));
        }
    }

    public List<String> validateFiles() {
        try {
            return read(getDataFolder().toPath()).warnings();
        } catch (IOException | InvalidConfigurationException e) {
            getLogger().log(Level.WARNING, "Validate could not read the config", e);
            return List.of(String.valueOf(e.getMessage()));
        }
    }

    private SettingsLoader.Result read(Path folder) throws IOException, InvalidConfigurationException {
        return SettingsLoader.load(
            Files.readString(folder.resolve("config.yml"), StandardCharsets.UTF_8),
            Files.readString(folder.resolve("messages.yml"), StandardCharsets.UTF_8)
        );
    }

    private String template(String name) throws IOException {
        try (InputStream in = getResource(name)) {
            if (in == null) throw new IOException(name + " is missing from the jar");
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
