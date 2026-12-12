package dev.revsies.instantsmelt.config;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.bukkit.configuration.InvalidConfigurationException;

public final class YamlError {
    private static final Pattern LINE = Pattern.compile("line (\\d+)");

    private YamlError() {}

    public static InvalidConfigurationException wrap(String fileName, InvalidConfigurationException cause) {
        return new InvalidConfigurationException(describe(fileName, String.valueOf(cause.getMessage())), cause);
    }

    static String describe(String fileName, String message) {
        List<String> lines = message.lines().map(String::strip).filter(line -> !line.isEmpty()).toList();
        String problem = lines.stream().filter(line -> line.startsWith("found") || line.startsWith("expected")).reduce((first, second) -> second).orElse(lines.isEmpty() ? "invalid YAML" : lines.getFirst());
        String lineNumber = "";
        Matcher matcher = LINE.matcher(message);
        while (matcher.find()) {
            lineNumber = " line " + matcher.group(1);
        }
        return fileName + lineNumber + ": " + problem;
    }
}
