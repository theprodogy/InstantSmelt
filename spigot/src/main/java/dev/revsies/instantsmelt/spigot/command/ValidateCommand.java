package dev.revsies.instantsmelt.spigot.command;

import java.util.List;

import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.spigot.message.Msg;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public final class ValidateCommand {
    private final SettingsStore store;

    public ValidateCommand(SettingsStore store) {
        this.store = store;
    }

    public void run(CommandSender sender) {
        List<String> warnings = store.validate();
        if (warnings.isEmpty()) {
            Msg.send(sender, store.settings(), "validate_ok");
            return;
        }
        for (String warning : warnings) {
            Msg.send(sender, store.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
        }
    }
}
