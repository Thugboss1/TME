// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.config;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import thelm.packageddraconic.tile.TileFusionCrafter;
import net.minecraftforge.common.MinecraftForge;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class PackagedDraconicConfig
{
    public static Configuration config;
    
    private PackagedDraconicConfig() {
    }
    
    public static void init(final File file) {
        MinecraftForge.EVENT_BUS.register((Object)PackagedDraconicConfig.class);
        (PackagedDraconicConfig.config = new Configuration(file)).load();
        init();
    }
    
    public static void init() {
        final String category = "blocks.fusion_crafter";
        TileFusionCrafter.energyCapacity = PackagedDraconicConfig.config.get(category, "energy_capacity", TileFusionCrafter.energyCapacity, "How much FE the Fusion Package Crafter should hold.", 0, Integer.MAX_VALUE).getInt();
        TileFusionCrafter.energyUsage = PackagedDraconicConfig.config.get(category, "energy_usage", TileFusionCrafter.energyUsage, "How much FE/t the Fusion Package Crafter should use.", 0, Integer.MAX_VALUE).getInt();
        TileFusionCrafter.drawMEEnergy = PackagedDraconicConfig.config.get(category, "draw_me_energy", TileFusionCrafter.drawMEEnergy, "Should the Fusion Packager Crafter draw energy from ME systems.").getBoolean();
        if (PackagedDraconicConfig.config.hasChanged()) {
            PackagedDraconicConfig.config.save();
        }
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("packageddraconic")) {
            init();
        }
    }
}
