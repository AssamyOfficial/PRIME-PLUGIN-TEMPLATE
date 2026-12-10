package corp.prime.template;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * Minimal entry point for a new PRIME plugin.
 *
 * Rename this class and package together with the main field in plugin.yml
 * when creating a product from this template.
 */
public final class PrimeTemplatePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("PRIME Plugin Template enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("PRIME Plugin Template disabled.");
    }
}
