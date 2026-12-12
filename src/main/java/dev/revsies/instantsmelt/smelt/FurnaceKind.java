package dev.revsies.instantsmelt.smelt;

import org.bukkit.Material;
import org.jetbrains.annotations.Nullable;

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

    public static @Nullable FurnaceKind of(Material material) {
        if (material == Material.FURNACE) return FURNACE;
        if (material == Material.SMOKER) return SMOKER;
        if (material == Material.BLAST_FURNACE) return BLAST_FURNACE;
        return null;
    }
}
