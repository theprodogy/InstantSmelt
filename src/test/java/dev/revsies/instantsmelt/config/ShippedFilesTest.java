package dev.revsies.instantsmelt.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

import org.junit.jupiter.api.Test;

final class ShippedFilesTest {

    @Test
    void shippedFilesLoadWithoutWarnings() throws Exception {
        SettingsLoader.Result result = SettingsLoader.load(resource("/config.yml"), resource("/messages.yml"));
        assertEquals(List.of(), result.warnings());
        assertEquals(1, result.settings().cookTime());
        assertTrue(result.settings().message("usage").contains("\\<reload|validate>"));
    }

    @Test
    void shippedFilesAreUnchangedByUpdater() throws Exception {
        for (String name : new String[] {"/config.yml", "/messages.yml"}) {
            String template = resource(name);
            assertFalse(ConfigUpdater.merge(template, template).changed(), name);
        }
    }

    private static String resource(String name) throws IOException {
        try (InputStream in = Objects.requireNonNull(ShippedFilesTest.class.getResourceAsStream(name), name)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
