package dev.revsies.instantsmelt.config;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

final class ConfigUpdaterTest {

    private static final String TEMPLATE = """
config_version: 1.1.0

enabled: true
# Ticks one item takes to cook
cook_time: 1
keep_fuel_ratio: true

blocks:
  furnace: true
  smoker: true
""";

    private static final String USER_OLD = """
config_version: 1.0.0
enabled: false
cook_time: 5
old_key: 3
blocks:
  furnace: false
""";

    @Test
    void userValuesKept() throws Exception {
        var result = ConfigUpdater.merge(TEMPLATE.strip(), USER_OLD.strip());
        assertTrue(result.text().contains("enabled: false"));
        assertTrue(result.text().contains("cook_time: 5"));
        assertTrue(result.text().contains("  furnace: false"));
    }

    @Test
    void commentKept() throws Exception {
        var result = ConfigUpdater.merge(TEMPLATE.strip(), USER_OLD.strip());
        assertTrue(result.text().contains("# Ticks one item takes to cook"));
    }

    @Test
    void newKeyAdded() throws Exception {
        var result = ConfigUpdater.merge(TEMPLATE.strip(), USER_OLD.strip());
        assertTrue(result.text().contains("keep_fuel_ratio: true"));
        assertTrue(result.text().contains("  smoker: true"));
    }

    @Test
    void versionFromTemplate() throws Exception {
        var result = ConfigUpdater.merge(TEMPLATE.strip(), USER_OLD.strip());
        assertTrue(result.text().contains("config_version: 1.1.0"));
    }

    @Test
    void removedKeyReported() throws Exception {
        var result = ConfigUpdater.merge(TEMPLATE.strip(), USER_OLD.strip());
        assertEquals(List.of("old_key"), result.removedKeys());
    }

    @Test
    void identicalFileNotChanged() throws Exception {
        var result = ConfigUpdater.merge(TEMPLATE.strip(), TEMPLATE.strip());
        assertFalse(result.changed());
    }

    @Test
    void quotedStringStaysQuoted() throws Exception {
        var result = ConfigUpdater.merge("prefix: \"<gray>a\"\n", "prefix: \"<red>b\"\n");
        assertTrue(result.text().contains("prefix: \"<red>b\""));
    }
}
