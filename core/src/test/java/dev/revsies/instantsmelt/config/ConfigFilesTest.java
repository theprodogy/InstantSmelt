package dev.revsies.instantsmelt.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

final class ConfigFilesTest {
    private static final String TEMPLATE = """
            config_version: 1.0.1

            # Ticks one item takes to cook
            cook_time: 1
            keep_fuel_ratio: true
            """;

    private static final String OLD_USER = """
            config_version: 1.0.0
            cook_time: 5
            """;

    @TempDir
    Path folder;

    @Test
    void missingFileIsCreatedFromTemplate() throws Exception {
        assertEquals(List.of(), ConfigFiles.prepare(folder, "config.yml", TEMPLATE));
        assertEquals(TEMPLATE, Files.readString(folder.resolve("config.yml"), StandardCharsets.UTF_8));
    }

    @Test
    void oldFileIsMergedOnceWithVersionNamedBackup() throws Exception {
        Files.writeString(folder.resolve("config.yml"), OLD_USER, StandardCharsets.UTF_8);
        List<String> first = ConfigFiles.prepare(folder, "config.yml", TEMPLATE);
        List<String> second = ConfigFiles.prepare(folder, "config.yml", TEMPLATE);

        assertEquals(1, first.size());
        assertEquals(List.of(), second);
        assertEquals(OLD_USER, Files.readString(folder.resolve("config_backup_1.0.0.yml"), StandardCharsets.UTF_8));
        String merged = Files.readString(folder.resolve("config.yml"), StandardCharsets.UTF_8);
        assertTrue(merged.contains("cook_time: 5"));
        assertTrue(merged.contains("# Ticks one item takes to cook"));
        try (Stream<Path> files = Files.list(folder)) {
            assertEquals(2, files.count());
        }
    }
}
