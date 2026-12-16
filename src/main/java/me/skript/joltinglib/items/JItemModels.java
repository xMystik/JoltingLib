package me.skript.joltinglib.items;

import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;

/** Stateless item-model configuration helpers. Legacy numeric model settings remain valid. */
public final class JItemModels {
    private JItemModels() {}

    public static NamespacedKey parse(String value) {
        if (value == null || value.isBlank()) return null;
        String key = value.trim();
        NamespacedKey parsed = NamespacedKey.fromString(key);
        if (!key.matches("[a-z0-9._-]+:[a-z0-9/._-]+") || parsed == null)
            throw new IllegalArgumentException("Item model must be a namespaced key, e.g. nexo:information");
        return parsed;
    }

    /** Reads item-model alongside the existing model/model-data/custom-model-data field. */
    public static NamespacedKey read(ConfigurationSection section, String legacyPath) {
        if (section == null) return null;
        int separator = legacyPath.lastIndexOf('.');
        String path = (separator < 0 ? "" : legacyPath.substring(0, separator + 1)) + "item-model";
        return parse(section.getString(path));
    }

    public static org.bukkit.inventory.ItemStack apply(org.bukkit.inventory.ItemStack item,
                                                       ConfigurationSection section, String legacyPath) {
        NamespacedKey key = read(section, legacyPath);
        if (key != null) item.editMeta(meta -> meta.setItemModel(key));
        return item;
    }
}
