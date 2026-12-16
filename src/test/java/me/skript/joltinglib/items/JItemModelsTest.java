package me.skript.joltinglib.items;

import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JItemModelsTest {
    @Test void missingModelPreservesLegacy() {
        assertNull(JItemModels.parse(null));
        assertNull(JItemModels.parse(" "));
        var config = new YamlConfiguration();
        config.set("icon.model", 114);
        assertNull(JItemModels.read(config, "icon.model"));
    }
    @Test void readsSiblingForAllLegacyNames() {
        var config = new YamlConfiguration();
        config.set("icon.item-model", "nexo:information");
        for (String legacy : new String[]{"model", "model-data", "custom-model-data"})
            assertEquals("nexo:information", JItemModels.read(config, "icon." + legacy).toString());
    }
    @Test void readsRootAndNestedSection() {
        var config = new YamlConfiguration();
        config.set("icon.item-model", "jolten:ui/info");
        assertEquals("jolten:ui/info", JItemModels.read(config.getConfigurationSection("icon"), "model").toString());
    }
    @Test void rejectsAmbiguousOrInvalidKeys() {
        for (String key : new String[]{"114", "information", "nexo:BadName", "nexo:has space", ":", "a:b:c"})
            assertThrows(IllegalArgumentException.class, () -> JItemModels.parse(key), key);
    }
}
