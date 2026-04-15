// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "energyconverters")
@Config(modid = "energyconverters")
public class EnergyConvertersConfig
{
    @Config.Comment({ "Maximum amount of energy the bridge can buffer. This needs to be >0 otherwise, the bridge is not able to convert energy" })
    @Config.Name("energyBridgeBuffer")
    @Config.RangeInt(min = 0)
    public static double bridgeEnergyBuffer;
    @Config.Comment({ "EU (IndustrialCraft2) to Energy Converters internal energy conversion factor. 1 EU is converted into this amount of Energy Converters Energy" })
    @Config.Name("euConversionFactor")
    @Config.RangeDouble(min = 0.001)
    public static double ic2Conversion;
    @Config.Comment({ "RF (RedstoneFlux) to Energy Converters internal energy conversion factor. 1 RF is converted into this amount of Energy Converters Energy" })
    @Config.Name("rfConversionFactor")
    @Config.RangeDouble(min = 0.001)
    public static double rfConversion;
    @Config.Comment({ "FE (ForgeEnergy) to Energy Converters internal energy conversion factor. 1 FE is converted into this amount of Energy Converters Energy" })
    @Config.Name("feConversionFactor")
    @Config.RangeDouble(min = 0.001)
    public static double feConversion;
    @Config.Comment({ "MJ (Buildcraft) to Energy Converters internal energy conversion factor. 1 MJ is converted into this amount of Energy Converters Energy" })
    @Config.Name("mjConversionFactor")
    @Config.RangeDouble(min = 0.001)
    public static double mjConversion;
    @Config.Comment({ "Tesla to Energy Converters internal energy conversion factor. 1 Tesla is converted into this amount of Energy Converters Energy" })
    @Config.Name("teslaConversionFactor")
    @Config.RangeDouble(min = 0.001)
    public static double teslaConversion;
    @Config.Comment({ "Percentage of energy lost on conversion." })
    @Config.Name("conversionLoss")
    @Config.RangeDouble(min = 0.0, max = 100.0)
    public static double conversionLoss;
    @Config.Comment({ "Controls if hints should be shown in the tooltip for certain problematic converter blocks. To modpack makers: Do not disable this without providing alternative hints." })
    @Config.Name("showInfoTooltips")
    public static boolean showInfoTooltips;
    
    static {
        EnergyConvertersConfig.bridgeEnergyBuffer = 10000.0;
        EnergyConvertersConfig.ic2Conversion = 4.0;
        EnergyConvertersConfig.rfConversion = 1.0;
        EnergyConvertersConfig.feConversion = 1.0;
        EnergyConvertersConfig.mjConversion = 15.0;
        EnergyConvertersConfig.teslaConversion = 1.0;
        EnergyConvertersConfig.conversionLoss = 0.0;
        EnergyConvertersConfig.showInfoTooltips = true;
    }
    
    @Mod.EventBusSubscriber
    private static class EventHandler
    {
        @SubscribeEvent
        public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
            if ("energyconverters".equals(event.getModID())) {
                ConfigManager.sync("energyconverters", Config.Type.INSTANCE);
            }
        }
    }
}
