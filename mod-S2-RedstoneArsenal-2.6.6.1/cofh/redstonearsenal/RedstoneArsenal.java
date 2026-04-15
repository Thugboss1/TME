// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.core.init.CoreEnchantments;
import cofh.redstonearsenal.init.RAEquipment;
import cofh.redstonearsenal.init.RAItems;
import cofh.redstonearsenal.init.RABlocks;
import cofh.redstonearsenal.init.RAProps;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.redstonearsenal.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "redstonearsenal", name = "Redstone Arsenal", version = "2.6.6", dependencies = "required-after:cofhcore@[4.6.0,4.7.0);after:thermalexpansion;", updateJSON = "https://raw.github.com/cofh/version/master/redstonearsenal_update.json", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class RedstoneArsenal
{
    public static final String MOD_ID = "redstonearsenal";
    public static final String MOD_NAME = "Redstone Arsenal";
    public static final String VERSION = "2.6.6";
    public static final String VERSION_MAX = "2.7.0";
    public static final String VERSION_GROUP = "required-after:redstonearsenal@[2.6.6,2.7.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/redstonearsenal_update.json";
    public static final String DEPENDENCIES = "required-after:cofhcore@[4.6.0,4.7.0);after:thermalexpansion;";
    public static final String MOD_GUI_FACTORY = "cofh.redstonearsenal.gui.GuiConfigRAFactory";
    @Mod.Instance("redstonearsenal")
    public static RedstoneArsenal instance;
    @SidedProxy(clientSide = "cofh.redstonearsenal.proxy.ProxyClient", serverSide = "cofh.redstonearsenal.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG;
    public static final ConfigHandler CONFIG_CLIENT;
    public static CreativeTabs tabCommon;
    public static CreativeTabs tabItems;
    public static CreativeTabs tabBasicTools;
    public static CreativeTabs tabBasicCombat;
    public static CreativeTabs tabBasicArmor;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        RedstoneArsenal.CONFIG.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/redstonearsenal/common.cfg"), true));
        RedstoneArsenal.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/redstonearsenal/client.cfg"), true));
        RAProps.preInit();
        RABlocks.preInit();
        RAItems.preInit();
        RAEquipment.preInit();
        CoreEnchantments.register();
        RedstoneArsenal.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        RedstoneArsenal.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        RedstoneArsenal.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        RedstoneArsenal.CONFIG.cleanUp(false, true);
        RedstoneArsenal.CONFIG_CLIENT.cleanUp(false, true);
        RedstoneArsenal.LOG.info("Redstone Arsenal: Load Complete.");
    }
    
    static {
        LOG = LogManager.getLogger("redstonearsenal");
        CONFIG = new ConfigHandler("2.6.6");
        CONFIG_CLIENT = new ConfigHandler("2.6.6");
    }
}
