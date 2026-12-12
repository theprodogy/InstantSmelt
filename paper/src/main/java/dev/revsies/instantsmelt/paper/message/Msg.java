package dev.revsies.instantsmelt.paper.message;

import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.config.Settings;

public final class Msg {
    private static final MiniMessage MINI = MiniMessage.miniMessage();

    private Msg() {}

    public static void send(CommandSender to, Settings settings, String key, TagResolver... resolvers) {
        to.sendMessage(MINI.deserialize(settings.message("prefix") + settings.message(key), resolvers));
    }
}
