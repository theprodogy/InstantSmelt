package dev.revsies.instantsmelt.config;

import dev.revsies.instantsmelt.smelt.FurnaceKind;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;

import java.util.List;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;

public final class SettingsLoader {
    private static final List<String> MESSAGE_KEYS = List.of("prefix", "reloaded", "reload_failed", "validate_ok", "validate_warning", "usage", "no_permission");

    public record Result(Settings settings, List<String> warnings) {
        public Result {
            warnings = List.copyOf(warnings);
        }
    }

    private SettingsLoader() {}

    public static Result load(String configText, String messagesText) throws InvalidConfigurationException {
        YamlConfiguration config = parse("config.yml", configText);
        YamlConfiguration messages = parse("messages.yml", messagesText);
        List<String> warnings = new ArrayList<>();

        boolean enabled = bool(config, "enabled", true, warnings);
        boolean keepFuelRatio = bool(config, "keep_fuel_ratio", true, warnings);
        boolean infiniteFuel = bool(config, "infinite_fuel", false, warnings);

        int cookTime;
        if (!config.isInt("cook_time")) {
            warnings.add("config.yml: cook_time must be a whole number, using 1");
            cookTime = 1;
        } else {
            cookTime = config.getInt("cook_time");
            if (cookTime < 1) {
                warnings.add("config.yml: cook_time must be at least 1, using 1");
                cookTime = 1;
            }
            if (cookTime > Short.MAX_VALUE) {
                warnings.add("config.yml: cook_time is too high, using 32767");
                cookTime = Short.MAX_VALUE;
            }
        }

        Set<FurnaceKind> blocks = EnumSet.noneOf(FurnaceKind.class);
        for (FurnaceKind kind : FurnaceKind.values()) {
            String path = "blocks." + kind.configKey();
            if (!config.isBoolean(path)) {
                warnings.add("config.yml: " + path + " must be true or false, using true");
                blocks.add(kind);
            } else if (config.getBoolean(path)) {
                blocks.add(kind);
            }
        }

        ConfigurationSection section = config.getConfigurationSection("blocks");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                boolean known = false;
                for (FurnaceKind kind : FurnaceKind.values()) {
                    if (kind.configKey().equals(key)) {
                        known = true;
                        break;
                    }
                }
                if (!known) {
                    warnings.add("config.yml: blocks." + key + " is not a known block");
                }
            }
        }

        Map<String, String> texts = new HashMap<>();
        for (String key : MESSAGE_KEYS) {
            String value = messages.getString(key);
            if (value == null) {
                warnings.add("messages.yml: " + key + " is missing");
                value = "<red>Missing message: " + key;
            }
            texts.put(key, value);
        }

        return new Result(new Settings(enabled, cookTime, keepFuelRatio, infiniteFuel, blocks, texts), warnings);
    }

    private static YamlConfiguration parse(String name, String text) throws InvalidConfigurationException {
        YamlConfiguration cfg = new YamlConfiguration();
        try {
            cfg.loadFromString(text);
        } catch (InvalidConfigurationException e) {
            throw YamlError.wrap(name, e);
        }
        return cfg;
    }

    private static boolean bool(YamlConfiguration c, String path, boolean fallback, List<String> warnings) {
        if (!c.isBoolean(path)) {
            warnings.add("config.yml: " + path + " must be true or false, using " + fallback);
            return fallback;
        }
        return c.getBoolean(path);
    }
}
