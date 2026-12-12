package dev.revsies.instantsmelt.smelt;

public final class FuelScale {
    private FuelScale() {}

    public static int scale(int burnTime, int cookTime, int vanillaCookTime) {
        if (burnTime <= 0) return burnTime;
        long scaled = ((long) burnTime * cookTime + vanillaCookTime - 1) / vanillaCookTime;
        return (int) Math.min(Short.MAX_VALUE, Math.max(1L, scaled));
    }
}
