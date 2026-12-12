package dev.revsies.instantsmelt.command;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import dev.revsies.instantsmelt.InstantSmelt;
import dev.revsies.instantsmelt.message.Msg;

public final class InstantSmeltCommand implements TabExecutor {
    private static final String RELOAD = "instantsmelt.reload";
    private static final String VALIDATE = "instantsmelt.validate";

    private final InstantSmelt plugin;
    private final ReloadCommand reload;
    private final ValidateCommand validate;

    public InstantSmeltCommand(InstantSmelt plugin) {
        this.plugin = plugin;
        this.reload = new ReloadCommand(plugin);
        this.validate = new ValidateCommand(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String sub = args.length == 1 ? args[0].toLowerCase(Locale.ROOT) : "";
        switch (sub) {
            case "reload" -> {
                if (allowed(sender, RELOAD)) reload.run(sender);
            }
            case "validate" -> {
                if (allowed(sender, VALIDATE)) validate.run(sender);
            }
            default -> Msg.send(sender, plugin.settings(), "usage");
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 1) return List.of();
        String typed = args[0].toLowerCase(Locale.ROOT);
        List<String> options = new ArrayList<>();
        if (sender.hasPermission(RELOAD) && "reload".startsWith(typed)) options.add("reload");
        if (sender.hasPermission(VALIDATE) && "validate".startsWith(typed)) options.add("validate");
        return options;
    }

    private boolean allowed(CommandSender sender, String permission) {
        if (sender.hasPermission(permission)) return true;
        Msg.send(sender, plugin.settings(), "no_permission");
        return false;
    }
}
