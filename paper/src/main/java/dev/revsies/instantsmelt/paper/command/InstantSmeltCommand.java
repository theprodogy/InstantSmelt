package dev.revsies.instantsmelt.paper.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

import dev.revsies.instantsmelt.config.SettingsStore;
import dev.revsies.instantsmelt.paper.message.Msg;

public final class InstantSmeltCommand {
    private InstantSmeltCommand() {}

    public static LiteralCommandNode<CommandSourceStack> create(SettingsStore store) {
        return Commands.literal("instantsmelt")
                .requires(src -> src.getSender().hasPermission(ReloadCommand.PERMISSION) || src.getSender().hasPermission(ValidateCommand.PERMISSION))
                .executes(ctx -> {
                    Msg.send(ctx.getSource().getSender(), store.settings(), "usage");
                    return Command.SINGLE_SUCCESS;
                })
                .then(new ReloadCommand(store).node())
                .then(new ValidateCommand(store).node())
                .build();
    }
}
