package dev.revsies.instantsmelt.spigot.message;

import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;
import dev.revsies.instantsmelt.config.Settings;

public final class Msg {
    private static final MiniMessage MINI = MiniMessage.miniMessage();
    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.builder()
            .character(LegacyComponentSerializer.SECTION_CHAR)
            .hexColors()
            .useUnusualXRepeatedCharacterHexFormat()
            .build();

    private Msg() {}

    public static String render(Settings settings, String key, TagResolver... resolvers) {
        return LEGACY.serialize(MINI.deserialize(settings.message("prefix") + settings.message(key), resolvers));
    }

    public static void send(CommandSender to, Settings settings, String key, TagResolver... resolvers) {
        to.sendMessage(render(settings, key, resolvers));
    }
}
