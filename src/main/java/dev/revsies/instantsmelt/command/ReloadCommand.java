package dev.revsies.instantsmelt.command;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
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

    public LiteralArgumentBuilder<CommandSourceStack> node() {
        return Commands.literal("reload")
                .requires(src -> src.getSender().hasPermission("instantsmelt.reload"))
                .executes(this::run);
    }

    private int run(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        ReloadOutcome outcome = plugin.reloadAll();
        if (outcome.success()) {
            Msg.send(sender, plugin.settings(), "reloaded", Placeholder.unparsed("ms", Long.toString(outcome.millis())));
            for (String warning : outcome.warnings()) {
                Msg.send(sender, plugin.settings(), "validate_warning", Placeholder.unparsed("warning", warning));
            }
        } else {
            Msg.send(sender, plugin.settings(), "reload_failed", Placeholder.unparsed("error", outcome.error()));
        }
        return Command.SINGLE_SUCCESS;
    }
}
