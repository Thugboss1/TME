// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.config;

import net.minecraftforge.common.config.Config;

@Config(modid = "wings", name = "wings/ores", category = "")
public final class WingsOreConfig
{
    @Config.LangKey("config.wings.ores.entry.fairy_dust")
    @Config.RequiresMcRestart
    public static final VeinSettings FAIRY_DUST;
    @Config.LangKey("config.wings.ores.entry.amethyst")
    @Config.RequiresMcRestart
    public static final VeinSettings AMETHYST;
    
    private WingsOreConfig() {
    }
    
    static {
        FAIRY_DUST = new VeinSettings(9, 10, 0, 64);
        AMETHYST = new VeinSettings(8, 1, 0, 16);
    }
}
