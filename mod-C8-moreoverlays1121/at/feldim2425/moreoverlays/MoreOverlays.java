// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import at.feldim2425.moreoverlays.config.ConfigHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "moreoverlays", updateJSON = "https://raw.githubusercontent.com/feldim2425/Mod_Update-JSONs/master/MoreOverlays.json", version = "1.13", name = "MoreOverlays", clientSideOnly = true, dependencies = "required-after:forge@[14.22.0.2452,);after:jei@[4.7.11.102,);", guiFactory = "at.feldim2425.moreoverlays.config.GuiFactory", acceptedMinecraftVersions = "[1.12.1]")
public class MoreOverlays
{
    public static final String MOD_ID = "moreoverlays";
    public static final String NAME = "MoreOverlays";
    public static final String VERSION = "1.13";
    public static final String UPDATE_JSON = "https://raw.githubusercontent.com/feldim2425/Mod_Update-JSONs/master/MoreOverlays.json";
    @SidedProxy(clientSide = "at.feldim2425.moreoverlays.Proxy")
    public static Proxy proxy;
    public static Logger logger;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ConfigHandler.init(event);
        if (MoreOverlays.proxy != null) {
            MoreOverlays.proxy.preInit();
        }
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        if (MoreOverlays.proxy != null) {
            MoreOverlays.proxy.init();
        }
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (MoreOverlays.proxy != null) {
            MoreOverlays.proxy.postInit();
        }
    }
    
    static {
        MoreOverlays.logger = LogManager.getLogger("MoreOverlays");
    }
}
