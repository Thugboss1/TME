// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.config;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import thelm.packagedauto.tile.TileCrafter;
import thelm.packagedauto.tile.TilePackagerExtension;
import thelm.packagedauto.tile.TileUnpackager;
import thelm.packagedauto.tile.TilePackager;
import thelm.packagedauto.tile.TileEncoder;
import net.minecraftforge.common.MinecraftForge;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class PackagedAutoConfig
{
    public static Configuration config;
    
    private PackagedAutoConfig() {
    }
    
    public static void init(final File file) {
        MinecraftForge.EVENT_BUS.register((Object)PackagedAutoConfig.class);
        (PackagedAutoConfig.config = new Configuration(file)).load();
        init();
    }
    
    public static void init() {
        String category = "blocks.encoder";
        TileEncoder.patternSlots = PackagedAutoConfig.config.get(category, "pattern_slots", TileEncoder.patternSlots, "How many pattern slots should the Package Recipe Encoder have.", 1, 20).getInt();
        category = "blocks.packager";
        TilePackager.energyCapacity = PackagedAutoConfig.config.get(category, "energy_capacity", TilePackager.energyCapacity, "How much FE the Packager should hold.", 0, Integer.MAX_VALUE).getInt();
        TilePackager.energyReq = PackagedAutoConfig.config.get(category, "energy_req", TilePackager.energyReq, "How much FE the Packager should use.", 0, Integer.MAX_VALUE).getInt();
        TilePackager.energyUsage = PackagedAutoConfig.config.get(category, "energy_usage", TilePackager.energyUsage, "How much FE/t maximum the Packager should use.", 0, Integer.MAX_VALUE).getInt();
        TilePackager.drawMEEnergy = PackagedAutoConfig.config.get(category, "draw_me_energy", TilePackager.drawMEEnergy, "Should the Packager draw energy from ME systems.").getBoolean();
        category = "blocks.unpackager";
        TileUnpackager.energyCapacity = PackagedAutoConfig.config.get(category, "energy_capacity", TileUnpackager.energyCapacity, "How much FE the Unpackager should hold.", 0, Integer.MAX_VALUE).getInt();
        TileUnpackager.energyUsage = PackagedAutoConfig.config.get(category, "energy_usage", TileUnpackager.energyUsage, "How much FE/t maximum the Unpackager should use.", 0, Integer.MAX_VALUE).getInt();
        TileUnpackager.drawMEEnergy = PackagedAutoConfig.config.get(category, "draw_me_energy", TileUnpackager.drawMEEnergy, "Should the Unpackager draw energy from ME systems.").getBoolean();
        category = "blocks.packager_extension";
        TilePackagerExtension.energyCapacity = PackagedAutoConfig.config.get(category, "energy_capacity", TilePackagerExtension.energyCapacity, "How much FE the Packager Extension should hold.", 0, Integer.MAX_VALUE).getInt();
        TilePackagerExtension.energyReq = PackagedAutoConfig.config.get(category, "energy_req", TilePackagerExtension.energyReq, "How much FE the Packager Extension should use.", 0, Integer.MAX_VALUE).getInt();
        TilePackagerExtension.energyUsage = PackagedAutoConfig.config.get(category, "energy_usage", TilePackagerExtension.energyUsage, "How much FE/t maximum the Packager Extension should use.", 0, Integer.MAX_VALUE).getInt();
        TilePackagerExtension.drawMEEnergy = PackagedAutoConfig.config.get(category, "draw_me_energy", TilePackagerExtension.drawMEEnergy, "Should the Packager Extension draw energy from ME systems.").getBoolean();
        category = "blocks.crafter";
        TileCrafter.enabled = PackagedAutoConfig.config.get(category, "enabled", TileCrafter.enabled, "Should the Package Crafter be enabled.").setRequiresMcRestart(true).getBoolean();
        TileCrafter.energyCapacity = PackagedAutoConfig.config.get(category, "energy_capacity", TileCrafter.energyCapacity, "How much FE the Package Crafter should hold.", 0, Integer.MAX_VALUE).getInt();
        TileCrafter.energyReq = PackagedAutoConfig.config.get(category, "energy_req", TileCrafter.energyReq, "How much FE the Package Crafter should use.", 0, Integer.MAX_VALUE).getInt();
        TileCrafter.energyUsage = PackagedAutoConfig.config.get(category, "energy_usage", TileCrafter.energyUsage, "How much FE/t maximum the Package Crafter should use.", 0, Integer.MAX_VALUE).getInt();
        TileCrafter.drawMEEnergy = PackagedAutoConfig.config.get(category, "draw_me_energy", TileCrafter.drawMEEnergy, "Should the Packager Crafter draw energy from ME systems.").getBoolean();
        if (PackagedAutoConfig.config.hasChanged()) {
            PackagedAutoConfig.config.save();
        }
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("packagedauto")) {
            init();
        }
    }
}
