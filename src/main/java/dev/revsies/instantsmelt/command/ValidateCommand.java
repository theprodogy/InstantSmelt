package dev.revsies.instantsmelt.command;

import java.util.List;

import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.InstantSmelt;
import dev.revsies.instantsmelt.message.Msg;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public final class ValidateCommand {
    private final InstantSmelt plugin;

    public ValidateCommand(InstantSmelt plugin) {
        this.plugin = plugin;
    }

    public void run(CommandSender sender) {
        List<String> warnings = plugin.validateFiles();
        if (warnings.isEmpty()) {
            Msg.send(sender, plugin.settings(), "validate_ok");
            return;
        }
        for (String warning : warnings) {
            Msg.send(sender, plugin.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
        }
    }
}
