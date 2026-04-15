// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;

public class MekanismConfig
{
    private static MekanismConfig LOCAL;
    private static MekanismConfig SERVER;
    public GeneralConfig general;
    public ClientConfig client;
    public UsageConfig usage;
    public StorageConfig storage;
    public GeneratorsConfig generators;
    public ToolsConfig tools;
    
    public MekanismConfig() {
        this.general = new GeneralConfig();
        this.client = new ClientConfig();
        this.usage = new UsageConfig();
        this.storage = new StorageConfig();
        this.generators = (Loader.isModLoaded("mekanismgenerators") ? new GeneratorsConfig() : null);
        this.tools = (Loader.isModLoaded("mekanismtools") ? new ToolsConfig() : null);
    }
    
    public static MekanismConfig current() {
        return (MekanismConfig.SERVER != null) ? MekanismConfig.SERVER : MekanismConfig.LOCAL;
    }
    
    public static MekanismConfig local() {
        return MekanismConfig.LOCAL;
    }
    
    public static void setSyncedConfig(@Nullable final MekanismConfig newConfig) {
        if (newConfig != null) {
            newConfig.client = MekanismConfig.LOCAL.client;
        }
        MekanismConfig.SERVER = newConfig;
    }
    
    static {
        MekanismConfig.LOCAL = new MekanismConfig();
        MekanismConfig.SERVER = null;
    }
}
