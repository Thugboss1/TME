// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.proxy;

import jeresources.config.Settings;
import jeresources.registry.EnchantmentRegistry;
import jeresources.compatibility.Compatibility;
import jeresources.registry.WorldGenRegistry;
import jeresources.registry.VillagerRegistry;
import jeresources.registry.PlantRegistry;
import jeresources.registry.MobRegistry;
import jeresources.registry.DungeonRegistry;

public class CommonProxy
{
    public void initCompatibility() {
        DungeonRegistry.getInstance().clear();
        MobRegistry.getInstance().clear();
        PlantRegistry.getInstance().clear();
        VillagerRegistry.getInstance().clear();
        WorldGenRegistry.getInstance().clear();
        Compatibility.init();
        EnchantmentRegistry.getInstance().removeAll(Settings.excludedEnchants);
    }
}
