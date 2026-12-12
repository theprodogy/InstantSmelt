package dev.revsies.instantsmelt.smelt;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.FurnaceStartSmeltEvent;
import dev.revsies.instantsmelt.config.Settings;
import java.util.function.Supplier;

public final class InstantCookListener implements Listener {
    private final Supplier<Settings> settings;

    public InstantCookListener(Supplier<Settings> settings) {
        this.settings = settings;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onStartSmelt(FurnaceStartSmeltEvent event) {
        Settings s = settings.get();
        FurnaceKind.of(event.getBlock().getType()).filter(s::appliesTo).ifPresent(kind -> event.setTotalCookTime(s.cookTime()));
    }
}
