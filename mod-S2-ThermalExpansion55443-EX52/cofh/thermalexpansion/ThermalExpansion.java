// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion;

import org.apache.logging.log4j.LogManager;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import cofh.thermalexpansion.util.managers.dynamo.EnervationManager;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import cofh.thermalexpansion.util.managers.dynamo.CompressionManager;
import cofh.thermalexpansion.util.managers.dynamo.MagmaticManager;
import cofh.thermalexpansion.util.managers.dynamo.SteamManager;
import cofh.thermalexpansion.util.managers.device.FactorizerManager;
import cofh.thermalexpansion.util.managers.device.DiffuserManager;
import cofh.thermalexpansion.util.managers.device.XpCollectorManager;
import cofh.thermalexpansion.util.managers.device.FisherManager;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import cofh.thermalexpansion.util.managers.device.CoolantManager;
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import cofh.thermalexpansion.util.managers.machine.PrecipitatorManager;
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import cofh.thermalexpansion.util.managers.machine.ChargerManager;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.thermalexpansion.network.PacketTEBase;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import java.util.List;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import cofh.thermalexpansion.util.IMCHandler;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import cofh.thermalexpansion.item.ItemMorb;
import cofh.thermalexpansion.item.ItemFlorb;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import cofh.thermalexpansion.util.parsers.ContentParser;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.thermalexpansion.init.TEPlugins;
import cofh.thermalexpansion.init.TESounds;
import cofh.thermalexpansion.init.TEItems;
import cofh.thermalexpansion.init.TEBlocks;
import cofh.thermalexpansion.init.TEProps;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.gui.GuiHandler;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.thermalexpansion.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thermalexpansion", name = "Thermal Expansion", version = "5.5.4", dependencies = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);required-after:codechickenlib@[3.1.7,);before:enderio", updateJSON = "https://raw.github.com/cofh/version/master/thermalexpansion_update.json", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class ThermalExpansion
{
    public static final String MOD_ID = "thermalexpansion";
    public static final String MOD_NAME = "Thermal Expansion";
    public static final String VERSION = "5.5.4";
    public static final String VERSION_MAX = "5.6.0";
    public static final String VERSION_GROUP = "required-after:thermalexpansion@[5.5.4,5.6.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/thermalexpansion_update.json";
    public static final String DEPENDENCIES = "required-after:cofhcore@[4.6.0,4.7.0);required-after:thermalfoundation@[2.6.0,2.7.0);required-after:codechickenlib@[3.1.7,);before:enderio";
    public static final String MOD_GUI_FACTORY = "cofh.thermalexpansion.gui.GuiConfigTEFactory";
    @Mod.Instance("thermalexpansion")
    public static ThermalExpansion instance;
    @SidedProxy(clientSide = "cofh.thermalexpansion.proxy.ProxyClient", serverSide = "cofh.thermalexpansion.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG;
    public static final ConfigHandler CONFIG_CLIENT;
    public static final GuiHandler GUI_HANDLER;
    public static CreativeTabs tabCommon;
    public static CreativeTabs tabItems;
    public static CreativeTabs tabUtils;
    public static CreativeTabs tabTools;
    public static CreativeTabs tabFlorbs;
    public static CreativeTabs tabMorbs;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThermalExpansion.CONFIG.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalexpansion/common.cfg"), true));
        ThermalExpansion.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/thermalexpansion/client.cfg"), true));
        TEProps.preInit();
        TEBlocks.preInit();
        TEItems.preInit();
        TESounds.preInit();
        TEPlugins.preInit();
        this.registerHandlers();
        ThermalExpansion.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        ContentParser.initialize();
        ThermalExpansion.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ContentParser.parseFiles();
        ItemFlorb.parseFlorbs();
        ItemMorb.parseMorbs();
        TEPlugins.initialize();
        this.initManagers();
        ContentParser.postProcess();
        ThermalExpansion.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        IMCHandler.INSTANCE.handleIMC((List<FMLInterModComms.IMCMessage>)FMLInterModComms.fetchRuntimeMessages((Object)this));
        ThermalExpansion.CONFIG.cleanUp(false, true);
        ThermalExpansion.CONFIG_CLIENT.cleanUp(false, true);
        ThermalExpansion.LOG.info("Thermal Expansion: Load Complete.");
    }
    
    @Mod.EventHandler
    public void handleIdMappingEvent(final FMLModIdMappingEvent event) {
        this.refreshManagers();
        ThermalExpansion.proxy.onIdRemap();
    }
    
    @Mod.EventHandler
    public void handleIMC(final FMLInterModComms.IMCEvent event) {
        this.preInitManagers();
        IMCHandler.INSTANCE.handleIMC((List<FMLInterModComms.IMCMessage>)event.getMessages());
    }
    
    private void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThermalExpansion.instance, (IGuiHandler)ThermalExpansion.GUI_HANDLER);
        PacketTEBase.initialize();
    }
    
    private void preInitManagers() {
        PulverizerManager.preInit();
        SawmillManager.preInit();
        SmelterManager.preInit();
        InsolatorManager.preInit();
        TransposerManager.preInit();
        EnchanterManager.preInit();
    }
    
    private void initManagers() {
        FurnaceManager.initialize();
        PulverizerManager.initialize();
        SawmillManager.initialize();
        SmelterManager.initialize();
        InsolatorManager.initialize();
        CompactorManager.initialize();
        CrucibleManager.initialize();
        RefineryManager.initialize();
        TransposerManager.initialize();
        ChargerManager.initialize();
        CentrifugeManager.initialize();
        BrewerManager.initialize();
        EnchanterManager.initialize();
        PrecipitatorManager.initialize();
        ExtruderManager.initialize();
        CoolantManager.initialize();
        TapperManager.initialize();
        FisherManager.initialize();
        XpCollectorManager.initialize();
        DiffuserManager.initialize();
        FactorizerManager.initialize();
    }
    
    private void refreshManagers() {
        FurnaceManager.refresh();
        PulverizerManager.refresh();
        SawmillManager.refresh();
        SmelterManager.refresh();
        InsolatorManager.refresh();
        CompactorManager.refresh();
        CrucibleManager.refresh();
        RefineryManager.refresh();
        TransposerManager.refresh();
        ChargerManager.refresh();
        CentrifugeManager.refresh();
        BrewerManager.refresh();
        EnchanterManager.refresh();
        PrecipitatorManager.refresh();
        ExtruderManager.refresh();
        TapperManager.refresh();
        FisherManager.refresh();
        XpCollectorManager.refresh();
        DiffuserManager.refresh();
        FactorizerManager.refresh();
        SteamManager.refresh();
        MagmaticManager.refresh();
        CompressionManager.refresh();
        ReactantManager.refresh();
        EnervationManager.refresh();
        NumismaticManager.refresh();
    }
    
    static {
        LOG = LogManager.getLogger("thermalexpansion");
        CONFIG = new ConfigHandler("5.5.4");
        CONFIG_CLIENT = new ConfigHandler("5.5.4");
        GUI_HANDLER = new GuiHandler();
    }
}
