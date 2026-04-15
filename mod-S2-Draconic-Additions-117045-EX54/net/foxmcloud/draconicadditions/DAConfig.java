// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.HashMap;
import java.io.File;
import com.brandon3055.brandonscore.handlers.FileHandler;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.brandonscore.registry.ModConfigProperty;
import java.util.Map;
import com.brandon3055.brandonscore.registry.ModConfigContainer;
import com.brandon3055.brandonscore.registry.IModConfigHelper;

@ModConfigContainer(modid = "draconicadditions")
public class DAConfig implements IModConfigHelper
{
    public static Map<String, String> comments;
    @ModConfigProperty(category = "Misc Tweaks", name = "Hermal - RF Generation", comment = "Modifies how much RF/t Hermal provides.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "4")
    public static int HERMAL_RF;
    
    public Configuration createConfiguration(final FMLPreInitializationEvent event) {
        return new Configuration(new File(FileHandler.brandon3055Folder, "DraconicAdditions.cfg"), true);
    }
    
    public String getCategoryComment(final String category) {
        return DAConfig.comments.getOrDefault(category, "");
    }
    
    public void onConfigChanged(final String propertyName, final String propertyCategory) {
        this.loadToolStats();
    }
    
    public void onConfigLoaded() {
        this.loadToolStats();
    }
    
    private void loadToolStats() {
        DAFeatures.chaoticStaffOfPower.loadStatConfig();
        DAFeatures.chaoticBow.loadStatConfig();
    }
    
    static {
        (DAConfig.comments = new HashMap<String, String>()).put("Armor Tweaks", "These allow you to tweak the stats of the armor found in this mod.");
        DAConfig.comments.put("Tool Tweaks", "These allow you to tweak the stats of the tools found in this mod.");
        DAConfig.comments.put("Bauble Tweaks", "These allow you to tweak the stats of the baubles found in this mod.");
        DAConfig.comments.put("Misc Tweaks", "Allows you to tweak various things about Draconic Evolution and Draconic Additions as a whole, such as fusion crafting power costs.");
        DAConfig.HERMAL_RF = 1000;
    }
    
    @Mod.EventBusSubscriber
    private static class EventHandler
    {
        @SubscribeEvent
        public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
            if (event.getModID().equals("draconicadditions")) {
                ConfigManager.sync("draconicadditions", Config.Type.INSTANCE);
            }
        }
    }
}
