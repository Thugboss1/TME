// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import jeresources.util.VillagersHelper;
import jeresources.registry.VillagerRegistry;
import jeresources.compatibility.minecraft.MinecraftCompat;
import jeresources.util.LogHelper;
import jeresources.json.WorldGenAdapter;
import jeresources.config.Settings;

public class Compatibility
{
    public static void init() {
        boolean initWorldGen = true;
        try {
            if (Settings.useDIYdata && WorldGenAdapter.hasWorldGenDIYData()) {
                WorldGenAdapter.readDIYData();
                initWorldGen = false;
            }
        }
        catch (final Exception e) {
            LogHelper.warn("Error during loading of DIY data", e);
        }
        try {
            new MinecraftCompat().init(initWorldGen);
        }
        catch (final Exception e) {
            LogHelper.warn("Error during loading of default minecraft compat", e);
        }
        VillagersHelper.initRegistry(VillagerRegistry.getInstance());
        DungeonRegistryImpl.commit();
        MobRegistryImpl.commit();
        PlantRegistryImpl.commit();
        if (initWorldGen) {
            WorldGenRegistryImpl.commit();
        }
    }
}
