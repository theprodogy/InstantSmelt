package dev.revsies.instantsmelt.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.configuration.InvalidConfigurationException;

import dev.revsies.instantsmelt.config.ConfigUpdater.Result;

public final class ConfigFiles {
    private ConfigFiles() {}

    public static List<String> prepare(Path folder, String name, String template) throws IOException, InvalidConfigurationException {
        Path file = folder.resolve(name);
        if (Files.notExists(file)) {
            Files.writeString(file, template, StandardCharsets.UTF_8);
            return List.of();
        }
        String user = Files.readString(file, StandardCharsets.UTF_8);
        Result result;
        try {
            result = ConfigUpdater.merge(template, user);
        } catch (InvalidConfigurationException e) {
            throw YamlError.wrap(name, e);
        }
        if (!result.changed()) {
            return List.of();
        }
        List<String> notes = new ArrayList<>();
        Path backup = backupPath(folder, name, result.oldVersion());
        Files.writeString(backup, user, StandardCharsets.UTF_8);
        notes.add(name + " updated, old copy saved as " + backup.getFileName());
        for (String key : result.removedKeys()) {
            notes.add(name + ": " + key + " is no longer used");
        }
        Files.writeString(file, result.text(), StandardCharsets.UTF_8);
        return notes;
    }

    private static Path backupPath(Path folder, String name, String oldVersion) {
        String base = name.substring(0, name.length() - ".yml".length()) + "_backup_" + oldVersion.replaceAll("[^A-Za-z0-9._-]", "_");
        Path backup = folder.resolve(base + ".yml");
        for (int i = 2; Files.exists(backup); i++) {
            backup = folder.resolve(base + "_" + i + ".yml");
        }
        return backup;
    }
}
