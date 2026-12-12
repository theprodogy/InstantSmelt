package dev.revsies.instantsmelt.paper.smelt;

import java.util.function.Supplier;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.FurnaceBurnEvent;

import dev.revsies.instantsmelt.config.Settings;
import dev.revsies.instantsmelt.smelt.FurnaceKind;

public final class InfiniteFuelListener implements Listener {
    private final Supplier<Settings> settings;

    public InfiniteFuelListener(Supplier<Settings> settings) {
        this.settings = settings;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBurn(FurnaceBurnEvent event) {
        Settings s = settings.get();
        if (!s.infiniteFuel()) return;
        FurnaceKind kind = FurnaceKind.of(event.getBlock().getType());
        if (kind == null || !s.appliesTo(kind)) return;
        event.setConsumeFuel(false);
    }
}
