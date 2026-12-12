package dev.revsies.instantsmelt.spigot.message;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

import dev.revsies.instantsmelt.config.Settings;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

final class MsgTest {
    private static final Settings SETTINGS = new Settings(true, 1, true, false, Set.of(), Map.of(
            "prefix", "<gray>[x]</gray> ",
            "reloaded", "<green>Reloaded in <white><ms></white> ms.",
            "money", "<#32CD32>5",
            "usage", "<red>Usage: /instantsmelt \\<reload|validate>"));

    @Test
    void placeholderAndNamedColors() {
        assertEquals("§7[x]§r §aReloaded in §f12§a ms.", Msg.render(SETTINGS, "reloaded", Placeholder.unparsed("ms", "12")));
    }

    @Test
    void hexColorUsesSpigotFormat() {
        assertEquals("§7[x]§r §x§3§2§c§d§3§25", Msg.render(SETTINGS, "money"));
    }

    @Test
    void escapedTagStaysLiteral() {
        assertEquals("§7[x]§r §cUsage: /instantsmelt <reload|validate>", Msg.render(SETTINGS, "usage"));
    }

    @Test
    void placeholderValueIsNotParsed() {
        assertEquals("§7[x]§r §aReloaded in §f<red>§a ms.", Msg.render(SETTINGS, "reloaded", Placeholder.unparsed("ms", "<red>")));
    }
}
