// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics;

import org.apache.logging.log4j.LogManager;
import cofh.thermaldynamics.util.TickHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.thermaldynamics.init.TDSounds;
import cofh.thermaldynamics.init.TDItems;
import cofh.thermaldynamics.init.TDBlocks;
import cofh.thermaldynamics.init.TDProps;
import cofh.thermaldynamics.duct.attachments.cover.CoverHelper;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermaldynamics.gui.GuiHandler;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.thermaldynamics.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thermaldynamics", name = "Thermal Dynamics", version = "2.5.5", dependencies = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);required-after:codechickenlib@[3.2.2,);after:thermalexpansion", updateJSON = "https://raw.github.com/cofh/version/master/thermaldynamics_update.json", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class ThermalDynamics
{
    public static final String MOD_ID = "thermaldynamics";
    public static final String MOD_NAME = "Thermal Dynamics";
    public static final String VERSION = "2.5.5";
    public static final String VERSION_MAX = "2.6.0";
    public static final String VERSION_GROUP = "required-after:thermaldynamics@[2.5.5,2.6.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/thermaldynamics_update.json";
    public static final String DEPENDENCIES = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);required-after:codechickenlib@[3.2.2,);after:thermalexpansion";
    public static final String MOD_GUI_FACTORY = "cofh.thermaldynamics.gui.GuiConfigTDFactory";
    @Mod.Instance("thermaldynamics")
    public static ThermalDynamics instance;
    @SidedProxy(clientSide = "cofh.thermaldynamics.proxy.ProxyClient", serverSide = "cofh.thermaldynamics.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG;
    public static final ConfigHandler CONFIG_CLIENT;
    public static final GuiHandler GUI_HANDLER;
    public static CreativeTabs tabCommon;
    public static CreativeTabs tabItems;
    public static CreativeTabs tabUtils;
    public static CreativeTabs tabTools;
    public static CreativeTabs tabCovers;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThermalDynamics.CONFIG.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermaldynamics/common.cfg"), true));
        ThermalDynamics.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "cofh/thermaldynamics/client.cfg"), true));
        CoverHelper.loadCoverBlacklist(new File(CoreProps.configDir, "cofh/thermaldynamics"));
        TDProps.preInit();
        TDBlocks.preInit();
        TDItems.preInit();
        TDSounds.preInit();
        this.registerHandlers();
        ThermalDynamics.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        ThermalDynamics.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThermalDynamics.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        ThermalDynamics.CONFIG.cleanUp(false, true);
        ThermalDynamics.CONFIG_CLIENT.cleanUp(false, true);
        ThermalDynamics.LOG.info("Thermal Dynamics: Load Complete.");
    }
    
    private void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThermalDynamics.instance, (IGuiHandler)ThermalDynamics.GUI_HANDLER);
        MinecraftForge.EVENT_BUS.register((Object)TickHandler.INSTANCE);
    }
    
    static {
        LOG = LogManager.getLogger("thermaldynamics");
        CONFIG = new ConfigHandler("2.5.5");
        CONFIG_CLIENT = new ConfigHandler("2.5.5");
        GUI_HANDLER = new GuiHandler();
    }
}
