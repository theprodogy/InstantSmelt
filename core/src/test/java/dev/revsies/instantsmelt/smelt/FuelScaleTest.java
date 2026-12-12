package dev.revsies.instantsmelt.smelt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

final class FuelScaleTest {
    @Test
    void coalInFurnace() {
        assertEquals(8, FuelScale.scale(1600, 1, 200));
    }

    @Test
    void coalInBlastFurnace() {
        assertEquals(8, FuelScale.scale(800, 1, 100));
    }

    @Test
    void stickRoundsUpToOne() {
        assertEquals(1, FuelScale.scale(100, 1, 200));
    }

    @Test
    void vanillaCookTimeKeepsBurnTime() {
        assertEquals(1600, FuelScale.scale(1600, 200, 200));
    }

    @Test
    void hugeValueClamps() {
        assertEquals(32767, FuelScale.scale(20000, 200, 1));
    }

    @Test
    void zeroBurnTimeUnchanged() {
        assertEquals(0, FuelScale.scale(0, 1, 200));
    }
}
