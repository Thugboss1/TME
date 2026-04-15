// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed;

import org.rhino.vkfeed.event.EventHandlerManager;
import org.rhino.vkfeed.event.ConnectEventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.List;
import org.rhino.vkfeed.config.MutablePropertyString;
import org.rhino.vkfeed.config.MutablePropertyBoolean;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "vk_feed", version = "1.0", acceptedMinecraftVersions = "[1.12.2]")
public class VKFeedMod
{
    public static final String MODID = "vk_feed";
    public static final String VERSION = "1.0";
    public static final String URL = "http://ex-server.ru/mods/vkfeed/configuration.xml";
    @SideOnly(Side.CLIENT)
    private static Configuration configuration;
    @SideOnly(Side.CLIENT)
    private static String[] ignorableGuis;
    @SideOnly(Side.CLIENT)
    private static String[] tags;
    @SideOnly(Side.CLIENT)
    private static MutablePropertyBoolean ignoreFeed;
    @SideOnly(Side.CLIENT)
    private static MutablePropertyString lastFeedID;
    
    @SideOnly(Side.CLIENT)
    public static void saveConfiguration() {
        VKFeedMod.configuration.save();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isIgnoreFeed() {
        return VKFeedMod.ignoreFeed.get();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean setIgnoreFeed(final boolean ignore) {
        return VKFeedMod.ignoreFeed.set(ignore);
    }
    
    @SideOnly(Side.CLIENT)
    public static String getLastFeedID() {
        return VKFeedMod.lastFeedID.get();
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean setLastFeedID(final String id) {
        return VKFeedMod.lastFeedID.set(id);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasTags() {
        return VKFeedMod.tags.length > 0;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean containsTag(final List<String> feedTags) {
        for (final String tag : VKFeedMod.tags) {
            if (feedTags.contains(tag)) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasIgnorableGuis() {
        return VKFeedMod.ignorableGuis.length > 0;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean isIgnoreGui(final String className) {
        for (final String gui : VKFeedMod.ignorableGuis) {
            if (className.equals(gui)) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Mod.EventHandler
    public void preInitialization(final FMLPreInitializationEvent event) {
        (VKFeedMod.configuration = new Configuration(event.getSuggestedConfigurationFile())).load();
        VKFeedMod.lastFeedID = new MutablePropertyString(VKFeedMod.configuration, "last-feed-id", "main", "", "");
        VKFeedMod.ignoreFeed = new MutablePropertyBoolean(VKFeedMod.configuration, "ignore-feed", "main", false, "");
        VKFeedMod.ignorableGuis = VKFeedMod.configuration.getStringList("ignorable-guis", "main", new String[] { "ru.zixel.advancedtab.gui.tabs.TabGreetings" }, "");
        VKFeedMod.tags = VKFeedMod.configuration.getStringList("tags", "main", new String[] { "minecraft" }, "");
        saveConfiguration();
    }
    
    @Mod.EventHandler
    @SideOnly(Side.CLIENT)
    public void initialize(final FMLInitializationEvent event) {
        EventHandlerManager.registerEventHandler(new ConnectEventHandler());
    }
}
