// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.thermalcultivation.init.TCItems;
import cofh.thermalcultivation.init.TCBlocks;
import cofh.thermalcultivation.init.TCProps;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.thermalcultivation.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thermalcultivation", name = "Thermal Cultivation", version = "0.3.3", dependencies = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);after:thermalexpansion", updateJSON = "https://raw.github.com/cofh/version/master/thermalcultivation_update.json", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class ThermalCultivation
{
    public static final String MOD_ID = "thermalcultivation";
    public static final String MOD_NAME = "Thermal Cultivation";
    public static final String VERSION = "0.3.3";
    public static final String VERSION_MAX = "1.0.0";
    public static final String VERSION_GROUP = "required-after:thermalcultivation@[0.3.3,1.0.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/thermalcultivation_update.json";
    public static final String DEPENDENCIES = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);after:thermalexpansion";
    public static final String MOD_GUI_FACTORY = "cofh.thermalcultivation.gui.GuiConfigTCFactory";
    @Mod.Instance("thermalcultivation")
    public static ThermalCultivation instance;
    @SidedProxy(clientSide = "cofh.thermalcultivation.proxy.ProxyClient", serverSide = "cofh.thermalcultivation.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG;
    public static final ConfigHandler CONFIG_CLIENT;
    public static CreativeTabs tabCommon;
    public static CreativeTabs tabItems;
    public static CreativeTabs tabUtils;
    public static CreativeTabs tabTools;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThermalCultivation.CONFIG.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalcultivation/common.cfg"), true));
        ThermalCultivation.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalcultivation/client.cfg"), true));
        TCProps.preInit();
        TCBlocks.preInit();
        TCItems.preInit();
        this.registerHandlers();
        ThermalCultivation.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        ThermalCultivation.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThermalCultivation.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        ThermalCultivation.CONFIG.cleanUp(false, true);
        ThermalCultivation.CONFIG_CLIENT.cleanUp(false, true);
        ThermalCultivation.LOG.info("Thermal Cultivation: Load Complete.");
    }
    
    private void registerHandlers() {
    }
    
    static {
        LOG = LogManager.getLogger("thermalcultivation");
        CONFIG = new ConfigHandler("0.3.3");
        CONFIG_CLIENT = new ConfigHandler("0.3.3");
    }
}
