// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.config;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.config.Config;

@Config(modid = "thaumicjei")
public class ThaumicConfig
{
    @Config.RequiresMcRestart
    @Config.Comment({ "Allow the scanning of all items in game to show what items can make aspects. WARNING: This can be performance heavy but it won't add load time to the pack, everything is done in a new thread and it might take a while to appear in game!" })
    public static boolean enableAspectFromItemStacks;
    @Config.RequiresMcRestart
    @Config.Comment({ "Items blacklisted from the checking in the Aspect For ItemStack. Format: 'minecraft:stone'" })
    public static String[] blacklistedFromAspectChecking;
    @Config.Comment({ "If true the Aspect from ItemStack json will be created always on startup, if false if will be only be created if it doesn't exist" })
    public static boolean alwaysRecreateAspectFromItemStackFile;
    @Config.Comment({ "Allow to render the ItemStacks aspects in all GUI" })
    public static boolean forceAspectTooltipInAllGUI;
    @Config.Comment({ "Hide recipes from JEI if you don't have the research for it" })
    public static boolean hideRecipesIfMissingResearch;
    
    static {
        ThaumicConfig.enableAspectFromItemStacks = true;
        ThaumicConfig.blacklistedFromAspectChecking = new String[0];
        ThaumicConfig.alwaysRecreateAspectFromItemStackFile = true;
        ThaumicConfig.forceAspectTooltipInAllGUI = true;
        ThaumicConfig.hideRecipesIfMissingResearch = false;
    }
    
    @Mod.EventBusSubscriber(modid = "thaumicjei")
    private static class EventHandler
    {
        @SubscribeEvent
        public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
            if (event.getModID().equals("thaumicjei")) {
                ConfigManager.sync("thaumicjei", Config.Type.INSTANCE);
            }
        }
    }
}
