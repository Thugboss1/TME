// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation;

import net.minecraftforge.fluids.FluidRegistry;
import org.apache.logging.log4j.LogManager;
import cofh.thermalfoundation.network.PacketTFBase;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import cofh.thermalfoundation.util.LexiconManager;
import java.util.List;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import cofh.thermalfoundation.util.IMCHandler;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.core.init.CorePotions;
import cofh.core.init.CoreEnchantments;
import cofh.thermalfoundation.init.TFPlugins;
import cofh.thermalfoundation.init.TFSounds;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalfoundation.init.TFEquipment;
import cofh.thermalfoundation.init.TFItems;
import cofh.thermalfoundation.init.TFBlocks;
import cofh.thermalfoundation.init.TFProps;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalfoundation.gui.GuiHandler;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.thermalfoundation.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thermalfoundation", name = "Thermal Foundation", version = "2.6.3", dependencies = "required-after:cofhcore@[4.6.0,4.7.0);required-after:cofhworld@[1.2.0,2.0.0);before:enderio;before:immersiveengineering", updateJSON = "https://raw.github.com/cofh/version/master/thermalfoundation_update.json", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class ThermalFoundation
{
    public static final String MOD_ID = "thermalfoundation";
    public static final String MOD_NAME = "Thermal Foundation";
    public static final String VERSION = "2.6.3";
    public static final String VERSION_MAX = "2.7.0";
    public static final String VERSION_GROUP = "required-after:thermalfoundation@[2.6.3,2.7.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/thermalfoundation_update.json";
    public static final String DEPENDENCIES = "required-after:cofhcore@[4.6.0,4.7.0);required-after:cofhworld@[1.2.0,2.0.0);before:enderio;before:immersiveengineering";
    public static final String MOD_GUI_FACTORY = "cofh.thermalfoundation.gui.GuiConfigTFFactory";
    @Mod.Instance("thermalfoundation")
    public static ThermalFoundation instance;
    @SidedProxy(clientSide = "cofh.thermalfoundation.proxy.ProxyClient", serverSide = "cofh.thermalfoundation.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG;
    public static final ConfigHandler CONFIG_CLIENT;
    public static final GuiHandler GUI_HANDLER;
    public static CreativeTabs tabCommon;
    public static CreativeTabs tabItems;
    public static CreativeTabs tabUtils;
    public static CreativeTabs tabTools;
    public static CreativeTabs tabMisc;
    public static CreativeTabs tabBasicTools;
    public static CreativeTabs tabBasicCombat;
    public static CreativeTabs tabBasicArmor;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThermalFoundation.CONFIG.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalfoundation/common.cfg"), true));
        ThermalFoundation.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalfoundation/client.cfg"), true));
        TFProps.preInit();
        TFBlocks.preInit();
        TFItems.preInit();
        TFEquipment.preInit();
        TFFluids.preInit();
        TFSounds.preInit();
        TFPlugins.preInit();
        CoreEnchantments.register();
        CorePotions.register();
        this.registerHandlers();
        ThermalFoundation.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        ThermalFoundation.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThermalFoundation.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        IMCHandler.INSTANCE.handleIMC((List<FMLInterModComms.IMCMessage>)FMLInterModComms.fetchRuntimeMessages((Object)this));
        LexiconManager.loadComplete();
        ThermalFoundation.CONFIG.cleanUp(false, true);
        ThermalFoundation.CONFIG_CLIENT.cleanUp(false, true);
        ThermalFoundation.LOG.info("Thermal Foundation: Load Complete.");
    }
    
    @Mod.EventHandler
    public void handleServerStartedEvent(final FMLServerStartedEvent event) {
        TFFluids.refreshReferences();
    }
    
    @Mod.EventHandler
    public void handleIdMappingEvent(final FMLModIdMappingEvent event) {
        TFFluids.refreshReferences();
    }
    
    @Mod.EventHandler
    public void handleIMC(final FMLInterModComms.IMCEvent event) {
        TFPlugins.initialize();
        IMCHandler.INSTANCE.handleIMC((List<FMLInterModComms.IMCMessage>)event.getMessages());
    }
    
    private void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThermalFoundation.instance, (IGuiHandler)ThermalFoundation.GUI_HANDLER);
        LexiconManager.initialize();
        PacketTFBase.initialize();
    }
    
    static {
        LOG = LogManager.getLogger("thermalfoundation");
        CONFIG = new ConfigHandler("2.6.3");
        CONFIG_CLIENT = new ConfigHandler("2.6.3");
        GUI_HANDLER = new GuiHandler();
        FluidRegistry.enableUniversalBucket();
    }
}
