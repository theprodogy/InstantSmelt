package dev.revsies.instantsmelt.config;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.Nullable;

public final class ConfigUpdater {
    private static final Pattern KEY_LINE = Pattern.compile("^(\\s*)([A-Za-z0-9_-]+):(.*)$");
    private static final Pattern PLAIN = Pattern.compile("[A-Za-z0-9_.\\-/]+");

    public record Result(String text, List<String> removedKeys, boolean changed, String oldVersion) {
        public Result {
            removedKeys = List.copyOf(removedKeys);
        }
    }

    private record Level(int indent, String key) {}

    private ConfigUpdater() {}

    public static Result merge(String template, String user) throws InvalidConfigurationException {
        YamlConfiguration userConfig = new YamlConfiguration();
        userConfig.loadFromString(user);
        YamlConfiguration templateConfig = new YamlConfiguration();
        templateConfig.loadFromString(template);

        Deque<Level> stack = new ArrayDeque<>();
        List<String> out = new ArrayList<>();

        for (String line : template.split("\\R", -1)) {
            String trimmed = line.strip();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                out.add(line);
                continue;
            }
            Matcher m = KEY_LINE.matcher(line);
            if (!m.matches()) {
                out.add(line);
                continue;
            }
            int indent = m.group(1).length();
            String key = m.group(2);
            String rest = m.group(3).strip();

            while (!stack.isEmpty() && stack.peek().indent() >= indent) {
                stack.pop();
            }

            StringBuilder pathBuilder = new StringBuilder();
            stack.descendingIterator().forEachRemaining(level -> pathBuilder.append(level.key()).append('.'));
            pathBuilder.append(key);
            String path = pathBuilder.toString();

            if (rest.isEmpty()) {
                stack.push(new Level(indent, key));
                out.add(line);
                continue;
            }

            if (path.equals("config_version") || !userConfig.isSet(path) || userConfig.isConfigurationSection(path)) {
                out.add(line);
                continue;
            }

            out.add(m.group(1) + key + ": " + format(userConfig.get(path), rest));
        }

        List<String> removed = new ArrayList<>();
        for (String path : userConfig.getKeys(true)) {
            if (!userConfig.isConfigurationSection(path) && !templateConfig.contains(path)) {
                removed.add(path);
            }
        }

        String text = String.join("\n", out);
        boolean changed = !text.equals(user.replace("\r\n", "\n"));
        String oldVersion = String.valueOf(userConfig.get("config_version", "unknown"));
        return new Result(text, removed, changed, oldVersion);
    }

    private static String format(@Nullable Object value, String templateRaw) {
        if (value instanceof String s) {
            if (templateRaw.startsWith("'")) {
                return "'" + s.replace("'", "''") + "'";
            }
            if (PLAIN.matcher(s).matches() && !templateRaw.startsWith("\"")) {
                return s;
            }
            return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
        }
        return String.valueOf(value);
    }
}
