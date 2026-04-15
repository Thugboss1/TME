// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.draconicevolution.utils.LogHelper;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.SidedProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "draconicadditions", name = "Draconic Additions", version = "1.17.0", guiFactory = "net.foxmcloud.draconicadditions.DAGuiFactory", dependencies = "required-after:draconicevolution;required-after:baubles", acceptedMinecraftVersions = "[1.12.2]")
public class DraconicAdditions
{
    public static final String MODID = "draconicadditions";
    public static final String NAME = "Draconic Additions";
    public static final String PROXY_COMMON = "net.foxmcloud.draconicadditions.CommonProxy";
    public static final String PROXY_CLIENT = "net.foxmcloud.draconicadditions.client.ClientProxy";
    public static final String VERSION = "1.17.0";
    public static final String GUI_FACTORY = "net.foxmcloud.draconicadditions.DAGuiFactory";
    public static final String MODID_PREFIX = "draconicadditions:";
    public static final String networkChannelName = "DAdditionsNC";
    public static final String dependencies = "required-after:draconicevolution;required-after:baubles";
    public static SimpleNetworkWrapper network;
    public static Logger logger;
    @Mod.Instance("draconicadditions")
    public static DraconicAdditions instance;
    @SidedProxy(clientSide = "net.foxmcloud.draconicadditions.client.ClientProxy", serverSide = "net.foxmcloud.draconicadditions.CommonProxy")
    public static CommonProxy proxy;
    
    public DraconicAdditions() {
        if (!Loader.isModLoaded("draconicevolution")) {
            DraconicAdditions.logger.log(Level.INFO, "Wait a second, I don't see Draconic Evolution...  ABORT ABORT ABORT!");
            throw new Error("Draconic Evolution is not loaded.  It is required for Draconic Additions to work.");
        }
        DraconicAdditions.logger.log(Level.INFO, "I see you, Draconic Evolution...  Ready for a boost?");
        LogHelper.info((Object)"Upping the potential for my draconic arsonal?  You bet!!!");
        if (Loader.isModLoaded("baubles")) {
            DraconicAdditions.logger.log(Level.INFO, "Then let's do this!");
            DraconicAdditions.logger.log(Level.INFO, "Hello Minecraft!!!");
            return;
        }
        DraconicAdditions.logger.log(Level.INFO, "Then let's d- Wait a second, I don't see Baubles...  ABORT ABORT ABORT!");
        throw new Error("Baubles is not loaded.  It is required for Draconic Additions to work.");
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        DraconicAdditions.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        GUIHandler.initialize();
        DraconicAdditions.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        DraconicAdditions.proxy.postInit(event);
    }
    
    static {
        DraconicAdditions.logger = LogManager.getLogger("draconicadditions");
    }
}
