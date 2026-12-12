package dev.revsies.instantsmelt.command;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import org.bukkit.command.CommandSender;
import dev.revsies.instantsmelt.InstantSmelt;
import dev.revsies.instantsmelt.message.Msg;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import java.util.List;

public final class ValidateCommand {
    private final InstantSmelt plugin;

    public ValidateCommand(InstantSmelt plugin) {
        this.plugin = plugin;
    }

    public LiteralArgumentBuilder<CommandSourceStack> node() {
        return Commands.literal("validate")
                .requires(src -> src.getSender().hasPermission("instantsmelt.validate"))
                .executes(this::run);
    }

    private int run(CommandContext<CommandSourceStack> ctx) {
        CommandSender sender = ctx.getSource().getSender();
        List<String> warnings = plugin.validateFiles();
        if (warnings.isEmpty()) {
            Msg.send(sender, plugin.settings(), "validate_ok");
        } else {
            for (String w : warnings) {
                Msg.send(sender, plugin.settings(), "validate_warning", Placeholder.unparsed("warning", w));
            }
        }
        return Command.SINGLE_SUCCESS;
    }
}
