package dev.revsies.instantsmelt.command;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.revsies.instantsmelt.InstantSmelt;
import dev.revsies.instantsmelt.message.Msg;

public final class InstantSmeltCommand {
    private InstantSmeltCommand() {}

    public static LiteralCommandNode<CommandSourceStack> create(InstantSmelt plugin) {
        return Commands.literal("instantsmelt")
                .requires(src -> src.getSender().hasPermission("instantsmelt.reload") || src.getSender().hasPermission("instantsmelt.validate"))
                .executes(ctx -> {
                    Msg.send(ctx.getSource().getSender(), plugin.settings(), "usage");
                    return Command.SINGLE_SUCCESS;
                })
                .then(new ReloadCommand(plugin).node())
                .then(new ValidateCommand(plugin).node())
                .build();
    }
}
