package dev.revsies.instantsmelt.config;

import org.bukkit.configuration.InvalidConfigurationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import dev.revsies.instantsmelt.smelt.FurnaceKind;

final class SettingsLoaderTest {
    private static final String VALID_CONFIG = """
enabled: true
cook_time: 1
keep_fuel_ratio: true
infinite_fuel: false
blocks:
  furnace: true
  smoker: false
  blast_furnace: true
""";

    private static final String MESSAGES = """
prefix: "x"
reloaded: "x"
reload_failed: "x"
validate_ok: "x"
validate_warning: "x"
no_permission: "x"
usage: "x"
""";

    private static final String MESSAGES_NO_USAGE = """
prefix: "x"
reloaded: "x"
reload_failed: "x"
validate_ok: "x"
validate_warning: "x"
no_permission: "x"
""";

    @Test
    void validConfigHasNoWarnings() throws Exception {
        SettingsLoader.Result result = SettingsLoader.load(VALID_CONFIG, MESSAGES);
        assertTrue(result.warnings().isEmpty());
        assertEquals(1, result.settings().cookTime());
        assertFalse(result.settings().infiniteFuel());
        assertTrue(result.settings().blocks().contains(FurnaceKind.FURNACE));
        assertTrue(result.settings().blocks().contains(FurnaceKind.BLAST_FURNACE));
        assertFalse(result.settings().blocks().contains(FurnaceKind.SMOKER));
    }

    @Test
    void zeroCookTimeFallsBackToOne() throws Exception {
        String config = VALID_CONFIG.replace("cook_time: 1", "cook_time: 0");
        SettingsLoader.Result result = SettingsLoader.load(config, MESSAGES);
        assertEquals(1, result.settings().cookTime());
        assertEquals(1, result.warnings().size());
        assertTrue(result.warnings().get(0).contains("cook_time"));
    }

    @Test
    void unknownBlockIsReported() throws Exception {
        String config = VALID_CONFIG + "  campfire: true\n";
        SettingsLoader.Result result = SettingsLoader.load(config, MESSAGES);
        assertEquals(1, result.warnings().size());
        assertTrue(result.warnings().get(0).contains("blocks.campfire"));
    }

    @Test
    void missingMessageIsReported() throws Exception {
        SettingsLoader.Result result = SettingsLoader.load(VALID_CONFIG, MESSAGES_NO_USAGE);
        assertEquals(1, result.warnings().size());
        assertTrue(result.warnings().get(0).contains("usage"));
        assertNotNull(result.settings().message("usage"));
        assertFalse(result.settings().message("usage").isEmpty());
    }

    @Test
    void missingInfiniteFuelDefaultsToFalse() throws Exception {
        SettingsLoader.Result result = SettingsLoader.load(VALID_CONFIG.replace("infinite_fuel: false\n", ""), MESSAGES);
        assertFalse(result.settings().infiniteFuel());
        assertEquals(1, result.warnings().size());
    }

    @Test
    void brokenYamlThrows() throws Exception {
        InvalidConfigurationException e = assertThrows(InvalidConfigurationException.class, () -> SettingsLoader.load("enabled: [", MESSAGES));
        String message = String.valueOf(e.getMessage());
        assertTrue(message.startsWith("config.yml line "), message);
        assertFalse(message.contains("\n"), message);
    }
}
