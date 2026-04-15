// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.config;

import net.minecraftforge.common.config.ConfigManager;
import thaumicenergistics.api.config.PrefixSetting;
import appeng.api.config.TerminalStyle;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.common.config.Config;
import thaumicenergistics.api.IThEConfig;

@Config(modid = "thaumicenergistics")
public class ThEConfig implements IThEConfig
{
    @Config.Name("Essentia Container Capacity")
    @Config.Comment({ "Specifies how much a item that holds essentia can hold\nFor filling with Essentia Terminal\nBest to set it to how much the item can actually store" })
    public static Map<String, Integer> essentiaContainerCapacity;
    @Config.Name("Tick Rates")
    public static TickRates tickRates;
    @Config.Name("Client Config")
    public static Client client;
    
    @Override
    public Map<String, Integer> essentiaContainerCapacity() {
        return new HashMap<String, Integer>(ThEConfig.essentiaContainerCapacity);
    }
    
    @Override
    public int tickTimeEssentiaImportBusMin() {
        return ThEConfig.tickRates.tickTimeEssentiaImportBusMin;
    }
    
    @Override
    public int tickTimeEssentiaImportBusMax() {
        return ThEConfig.tickRates.tickTimeEssentiaImportBusMax;
    }
    
    @Override
    public int tickTimeEssentiaExportBusMin() {
        return ThEConfig.tickRates.tickTimeEssentiaExportBusMin;
    }
    
    @Override
    public int tickTimeEssentiaExportBusMax() {
        return ThEConfig.tickRates.tickTimeEssentiaExportBusMax;
    }
    
    @Override
    public int tickTimeEssentiaStorageBusMin() {
        return ThEConfig.tickRates.tickTimeEssentiaStorageBusMin;
    }
    
    @Override
    public int tickTimeEssentiaStorageBusMax() {
        return ThEConfig.tickRates.tickTimeEssentiaStorageBusMax;
    }
    
    @Override
    public TerminalStyle terminalStyle() {
        return ThEConfig.client.terminalStyle;
    }
    
    @Override
    public String modSearchPrefix() {
        return ThEConfig.client.modSearchPrefix;
    }
    
    @Override
    public PrefixSetting modSearchSetting() {
        return ThEConfig.client.modSearchSetting;
    }
    
    @Override
    public String aspectSearchPrefix() {
        return ThEConfig.client.aspectSearchPrefix;
    }
    
    @Override
    public PrefixSetting aspectSearchSetting() {
        return ThEConfig.client.aspectSearchSetting;
    }
    
    public static void save() {
        ConfigManager.sync("thaumicenergistics", Config.Type.INSTANCE);
    }
    
    static {
        ThEConfig.essentiaContainerCapacity = new HashMap<String, Integer>();
        ThEConfig.tickRates = new TickRates();
        ThEConfig.client = new Client();
        ThEConfig.essentiaContainerCapacity.put("thaumcraft:phial", 10);
    }
    
    public static class Client
    {
        @Config.Name("Terminal Style")
        public TerminalStyle terminalStyle;
        @Config.Name("Mod Search Prefix")
        public String modSearchPrefix;
        @Config.Name("Mod Search Setting")
        public PrefixSetting modSearchSetting;
        @Config.Name("Aspect Search Prefix")
        public String aspectSearchPrefix;
        @Config.Name("Aspect Search Setting")
        public PrefixSetting aspectSearchSetting;
        
        private Client() {
            this.terminalStyle = TerminalStyle.TALL;
            this.modSearchPrefix = "@";
            this.modSearchSetting = PrefixSetting.REQUIRE_PREFIX;
            this.aspectSearchPrefix = "#";
            this.aspectSearchSetting = PrefixSetting.REQUIRE_PREFIX;
        }
    }
    
    public static class TickRates
    {
        @Config.Name("Essentia Import Bus Min")
        public int tickTimeEssentiaImportBusMin;
        @Config.Name("Essentia Import Bus Max")
        public int tickTimeEssentiaImportBusMax;
        @Config.Name("Essentia Export Bus Min")
        public int tickTimeEssentiaExportBusMin;
        @Config.Name("Essentia Export Bus Max")
        public int tickTimeEssentiaExportBusMax;
        @Config.Name("Essentia Storage Bus Min")
        public int tickTimeEssentiaStorageBusMin;
        @Config.Name("Essentia Storage Bus Max")
        public int tickTimeEssentiaStorageBusMax;
        
        private TickRates() {
            this.tickTimeEssentiaImportBusMin = 5;
            this.tickTimeEssentiaImportBusMax = 40;
            this.tickTimeEssentiaExportBusMin = 5;
            this.tickTimeEssentiaExportBusMax = 60;
            this.tickTimeEssentiaStorageBusMin = 5;
            this.tickTimeEssentiaStorageBusMax = 60;
        }
    }
}
