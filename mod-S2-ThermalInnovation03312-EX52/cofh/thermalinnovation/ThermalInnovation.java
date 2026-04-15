// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.thermalinnovation.init.TIItems;
import cofh.thermalinnovation.init.TIBlocks;
import cofh.thermalinnovation.init.TIProps;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalinnovation.gui.GuiHandler;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.thermalinnovation.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thermalinnovation", name = "Thermal Innovation", version = "0.3.3", dependencies = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);after:thermalexpansion", updateJSON = "https://raw.github.com/cofh/version/master/thermalinnovation_update.json", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class ThermalInnovation
{
    public static final String MOD_ID = "thermalinnovation";
    public static final String MOD_NAME = "Thermal Innovation";
    public static final String VERSION = "0.3.3";
    public static final String VERSION_MAX = "1.0.0";
    public static final String VERSION_GROUP = "required-after:thermalinnovation@[0.3.3,1.0.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/thermalinnovation_update.json";
    public static final String DEPENDENCIES = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);after:thermalexpansion";
    public static final String MOD_GUI_FACTORY = "cofh.thermalinnovation.gui.GuiConfigTIFactory";
    @Mod.Instance("thermalinnovation")
    public static ThermalInnovation instance;
    @SidedProxy(clientSide = "cofh.thermalinnovation.proxy.ProxyClient", serverSide = "cofh.thermalinnovation.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG;
    public static final ConfigHandler CONFIG_CLIENT;
    public static final GuiHandler GUI_HANDLER;
    public static CreativeTabs tabCommon;
    public static CreativeTabs tabItems;
    public static CreativeTabs tabUtils;
    public static CreativeTabs tabTools;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThermalInnovation.CONFIG.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalinnovation/common.cfg"), true));
        ThermalInnovation.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalinnovation/client.cfg"), true));
        TIProps.preInit();
        TIBlocks.preInit();
        TIItems.preInit();
        this.registerHandlers();
        ThermalInnovation.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        ThermalInnovation.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThermalInnovation.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        ThermalInnovation.CONFIG.cleanUp(false, true);
        ThermalInnovation.CONFIG_CLIENT.cleanUp(false, true);
        ThermalInnovation.LOG.info("Thermal Innovation: Load Complete.");
    }
    
    private void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThermalInnovation.instance, (IGuiHandler)ThermalInnovation.GUI_HANDLER);
    }
    
    static {
        LOG = LogManager.getLogger("thermalinnovation");
        CONFIG = new ConfigHandler("0.3.3");
        CONFIG_CLIENT = new ConfigHandler("0.3.3");
        GUI_HANDLER = new GuiHandler();
    }
}
