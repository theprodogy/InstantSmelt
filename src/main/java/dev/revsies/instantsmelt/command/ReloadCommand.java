package dev.revsies.instantsmelt.command;

import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.InstantSmelt;
import dev.revsies.instantsmelt.config.ReloadOutcome;
import dev.revsies.instantsmelt.message.Msg;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public final class ReloadCommand {
    private final InstantSmelt plugin;

    public ReloadCommand(InstantSmelt plugin) {
        this.plugin = plugin;
    }

    public void run(CommandSender sender) {
        ReloadOutcome outcome = plugin.reloadAll();
        if (outcome.success()) {
            Msg.send(sender, plugin.settings(), "reloaded", Placeholder.unparsed("ms", Long.toString(outcome.millis())));
            for (String warning : outcome.warnings()) {
                Msg.send(sender, plugin.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
            }
        } else {
            Msg.send(sender, plugin.settings(), "reload_failed", Placeholder.unparsed("error", outcome.error()));
        }
    }
}
