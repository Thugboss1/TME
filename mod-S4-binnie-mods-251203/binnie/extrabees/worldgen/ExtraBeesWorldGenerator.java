// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.worldgen;

import forestry.api.apiculture.hives.IHiveDescription;
import binnie.core.util.Log;
import forestry.api.apiculture.hives.HiveManager;

public class ExtraBeesWorldGenerator
{
    public void doInit() {
        if (HiveManager.hiveRegistry == null) {
            Log.warning("Can't get hive registry, no hives will be generated in the world", new Object[0]);
            return;
        }
        HiveManager.hiveRegistry.registerHive("aqua", (IHiveDescription)BinnieHiveDescription.WATER);
        HiveManager.hiveRegistry.registerHive("marbla", (IHiveDescription)BinnieHiveDescription.MARBLE);
        HiveManager.hiveRegistry.registerHive("saxum", (IHiveDescription)BinnieHiveDescription.ROCK);
        HiveManager.hiveRegistry.registerHive("basalt", (IHiveDescription)BinnieHiveDescription.NETHER);
    }
}
