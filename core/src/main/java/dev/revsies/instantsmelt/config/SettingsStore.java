package dev.revsies.instantsmelt.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.bukkit.configuration.InvalidConfigurationException;
import org.jetbrains.annotations.Nullable;

public final class SettingsStore {
    private static final List<String> FILES = List.of("config.yml", "messages.yml");

    private final Path folder;
    private final Logger logger;
    private final Function<String, @Nullable InputStream> resources;
    private volatile SettingsLoader.@Nullable Result state;

    public SettingsStore(Path folder, Logger logger, Function<String, @Nullable InputStream> resources) {
        this.folder = folder;
        this.logger = logger;
        this.resources = resources;
    }

    public Settings settings() {
        SettingsLoader.Result current = state;
        if (current == null) throw new IllegalStateException("InstantSmelt is not loaded");
        return current.settings();
    }

    public ReloadOutcome reload() {
        long start = System.nanoTime();
        try {
            Files.createDirectories(folder);
            List<String> warnings = new ArrayList<>();
            for (String name : FILES) warnings.addAll(ConfigFiles.prepare(folder, name, template(name)));
            SettingsLoader.Result next = read();
            warnings.addAll(next.warnings());
            state = next;
            warnings.forEach(logger::warning);
            return ReloadOutcome.ok((System.nanoTime() - start) / 1_000_000L, warnings);
        } catch (IOException | InvalidConfigurationException e) {
            logger.log(Level.WARNING, "Reload failed, keeping old settings", e);
            return ReloadOutcome.failed(String.valueOf(e.getMessage()));
        }
    }

    public List<String> validate() {
        try {
            return read().warnings();
        } catch (IOException | InvalidConfigurationException e) {
            logger.log(Level.WARNING, "Validate could not read the config", e);
            return List.of(String.valueOf(e.getMessage()));
        }
    }

    private SettingsLoader.Result read() throws IOException, InvalidConfigurationException {
        return SettingsLoader.load(
            Files.readString(folder.resolve("config.yml"), StandardCharsets.UTF_8),
            Files.readString(folder.resolve("messages.yml"), StandardCharsets.UTF_8)
        );
    }

    private String template(String name) throws IOException {
        try (InputStream in = resources.apply(name)) {
            if (in == null) throw new IOException(name + " is missing from the jar");
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
