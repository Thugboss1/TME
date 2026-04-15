// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.config;

import net.minecraftforge.common.config.Config;

@Config(modid = "wings", name = "wings")
public final class WingsConfig
{
    @Config.LangKey("config.wings.wearObstructions")
    public static String[] wearObstructions;
    
    static {
        WingsConfig.wearObstructions = new String[] { "minecraft:elytra" };
    }
}
