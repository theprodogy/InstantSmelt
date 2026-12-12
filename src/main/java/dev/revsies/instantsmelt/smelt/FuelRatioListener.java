package dev.revsies.instantsmelt.smelt;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import dev.revsies.instantsmelt.config.Settings;
import java.util.function.Supplier;

public final class FuelRatioListener implements Listener {
    private final Supplier<Settings> settings;

    public FuelRatioListener(Supplier<Settings> settings) {
        this.settings = settings;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBurn(FurnaceBurnEvent event) {
        Settings s = settings.get();
        if (!s.keepFuelRatio()) return;
        FurnaceKind kind = FurnaceKind.of(event.getBlock().getType());
        if (kind == null || !s.appliesTo(kind)) return;
        event.setBurnTime(FuelScale.scale(event.getBurnTime(), s.cookTime(), kind.vanillaCookTime()));
    }
}
