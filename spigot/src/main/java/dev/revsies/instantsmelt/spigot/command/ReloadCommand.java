package dev.revsies.instantsmelt.spigot.command;

import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.config.ReloadOutcome;
import dev.revsies.instantsmelt.spigot.message.Msg;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public final class ReloadCommand {
    private final SettingsStore store;

    public ReloadCommand(SettingsStore store) {
        this.store = store;
    }

    public void run(CommandSender sender) {
        ReloadOutcome outcome = store.reload();
        if (outcome.success()) {
            Msg.send(sender, store.settings(), "reloaded", Placeholder.unparsed("ms", Long.toString(outcome.millis())));
            for (String warning : outcome.warnings()) {
                Msg.send(sender, store.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
            }
        } else {
            Msg.send(sender, store.settings(), "reload_failed", Placeholder.unparsed("error", outcome.error()));
        }
    }
}
