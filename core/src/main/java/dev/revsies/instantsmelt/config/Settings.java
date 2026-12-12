package dev.revsies.instantsmelt.config;

import java.util.Map;
import java.util.Set;
import dev.revsies.instantsmelt.smelt.FurnaceKind;

public record Settings(boolean enabled, int cookTime, boolean keepFuelRatio, boolean infiniteFuel, Set<FurnaceKind> blocks, Map<String, String> messages) {
    public Settings {
        blocks = Set.copyOf(blocks);
        messages = Map.copyOf(messages);
    }

    public boolean appliesTo(FurnaceKind kind) {
        return enabled && blocks.contains(kind);
    }

    public String message(String key) {
        return messages.getOrDefault(key, "");
    }
}
