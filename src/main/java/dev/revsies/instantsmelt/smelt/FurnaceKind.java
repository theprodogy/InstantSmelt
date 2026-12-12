package dev.revsies.instantsmelt.smelt;

import org.bukkit.Material;
import java.util.Optional;

public enum FurnaceKind {
    FURNACE("furnace", 200),
    SMOKER("smoker", 100),
    BLAST_FURNACE("blast_furnace", 100);

    private final String configKey;
    private final int vanillaCookTime;

    FurnaceKind(String configKey, int vanillaCookTime) {
        this.configKey = configKey;
        this.vanillaCookTime = vanillaCookTime;
    }

    public String configKey() {
        return configKey;
    }

    public int vanillaCookTime() {
        return vanillaCookTime;
    }

    public static Optional<FurnaceKind> of(Material material) {
        return switch (material) {
            case FURNACE -> Optional.of(FURNACE);
            case SMOKER -> Optional.of(SMOKER);
            case BLAST_FURNACE -> Optional.of(BLAST_FURNACE);
            default -> Optional.empty();
        };
    }
}
