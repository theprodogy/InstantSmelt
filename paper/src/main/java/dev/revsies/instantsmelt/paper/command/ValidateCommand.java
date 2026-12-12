package dev.revsies.instantsmelt.paper.command;

import java.util.List;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.paper.message.Msg;

public final class ValidateCommand {
    static final String PERMISSION = "instantsmelt.validate";

    private final SettingsStore store;

    public ValidateCommand(SettingsStore store) {
        this.store = store;
    }

    public LiteralArgumentBuilder<CommandSourceStack> node() {
        return Commands.literal("validate")
                .requires(src -> src.getSender().hasPermission(PERMISSION))
                .executes(this::run);
    }

    private int run(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        List<String> warnings = store.validate();
        if (warnings.isEmpty()) {
            Msg.send(sender, store.settings(), "validate_ok");
        } else {
            for (String warning : warnings) {
                Msg.send(sender, store.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
            }
        }
        return Command.SINGLE_SUCCESS;
    }
}
