package dev.revsies.instantsmelt.config;

import java.util.List;

public record ReloadOutcome(boolean success, long millis, List<String> warnings, String error) {
    public ReloadOutcome {
        warnings = List.copyOf(warnings);
    }

    public static ReloadOutcome ok(long millis, List<String> warnings) {
        return new ReloadOutcome(true, millis, warnings, "");
    }

    public static ReloadOutcome failed(String error) {
        return new ReloadOutcome(false, 0, List.of(), error);
    }
}
