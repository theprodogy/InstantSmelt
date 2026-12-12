package dev.revsies.instantsmelt.paper.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.CommandSender;

import dev.revsies.instantsmelt.config.ReloadOutcome;
import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.paper.message.Msg;

public final class ReloadCommand {
    static final String PERMISSION = "instantsmelt.reload";

    private final SettingsStore store;

    public ReloadCommand(SettingsStore store) {
        this.store = store;
    }

    public LiteralArgumentBuilder<CommandSourceStack> node() {
        return Commands.literal("reload")
                .requires(src -> src.getSender().hasPermission(PERMISSION))
                .executes(this::run);
    }

    private int run(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        ReloadOutcome outcome = store.reload();
        if (outcome.success()) {
            Msg.send(sender, store.settings(), "reloaded", Placeholder.unparsed("ms", Long.toString(outcome.millis())));
            for (String warning : outcome.warnings()) {
                Msg.send(sender, store.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
            }
        } else {
            Msg.send(sender, store.settings(), "reload_failed", Placeholder.unparsed("error", outcome.error()));
        }
        return Command.SINGLE_SUCCESS;
    }
}
