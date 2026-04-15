// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees;

import binnie.core.AbstractMod;
import binnie.core.network.BinniePacketHandler;
import binnie.core.proxy.IProxyCore;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import binnie.genetics.api.analyst.IAnalystManager;
import binnie.genetics.api.analyst.IAnalystPagePlugin;
import binnie.extrabees.genetics.gui.analyst.AnalystPagePlugin;
import binnie.genetics.api.GeneticsApi;
import binnie.core.Binnie;
import binnie.extrabees.genetics.BeeBreedingSystem;
import forestry.api.apiculture.BeeManager;
import net.minecraftforge.fml.common.network.IGuiHandler;
import binnie.core.gui.IBinnieGUID;
import binnie.core.gui.BinnieGUIHandler;
import binnie.extrabees.gui.ExtraBeesGUID;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import binnie.extrabees.utils.config.IConfigurable;
import binnie.extrabees.utils.config.ConfigurationMain;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import binnie.extrabees.modules.ModuleCore;
import net.minecraftforge.common.MinecraftForge;
import binnie.extrabees.utils.config.ConfigHandler;
import binnie.core.api.genetics.IBreedingSystem;
import net.minecraftforge.fml.common.SidedProxy;
import binnie.extrabees.proxy.ExtraBeesCommonProxy;
import net.minecraftforge.fml.common.Mod;
import binnie.core.modules.BlankModuleContainer;

@Mod(modid = "extrabees", name = "Binnie's Extra Bees", version = "2.5.1.203", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:binniecore")
public class ExtraBees extends BlankModuleContainer
{
    public static final String MODID = "extrabees";
    @Mod.Instance("extrabees")
    public static ExtraBees instance;
    @SidedProxy(clientSide = "binnie.extrabees.proxy.ExtraBeesClientProxy", serverSide = "binnie.extrabees.proxy.ExtraBeesCommonProxy")
    public static ExtraBeesCommonProxy proxy;
    public static IBreedingSystem beeBreedingSystem;
    public static ConfigHandler configHandler;
    
    public ExtraBees() {
        MinecraftForge.EVENT_BUS.register((Object)ModuleCore.class);
    }
    
    @Mod.EventHandler
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        final File configFile = new File(event.getModConfigurationDirectory(), "forestry/extrabees/main.conf");
        (ExtraBees.configHandler = new ConfigHandler(configFile)).addConfigurable(new ConfigurationMain());
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new BinnieGUIHandler(ExtraBeesGUID.values()));
        if (BeeManager.beeRoot != null) {
            ExtraBees.beeBreedingSystem = new BeeBreedingSystem();
            Binnie.GENETICS.registerBreedingSystem(ExtraBees.beeBreedingSystem);
        }
        final IAnalystManager analystManager = GeneticsApi.analystManager;
        if (analystManager != null) {
            analystManager.registerAnalystPagePlugin(new AnalystPagePlugin());
        }
    }
    
    @Mod.EventHandler
    @Override
    public void init(final FMLInitializationEvent evt) {
        super.init(evt);
        ExtraBees.configHandler.reload(true);
    }
    
    @Override
    protected void registerModules() {
    }
    
    @Override
    public boolean isAvailable() {
        return true;
    }
    
    @Override
    public String getChannel() {
        return "EB";
    }
    
    @Override
    public IProxyCore getProxy() {
        return ExtraBees.proxy;
    }
    
    @Override
    public String getModId() {
        return "extrabees";
    }
    
    @Override
    public IBinnieGUID[] getGUIDs() {
        return ExtraBeesGUID.values();
    }
    
    @Override
    protected Class<? extends BinniePacketHandler> getPacketHandler() {
        return PacketHandler.class;
    }
    
    public static class PacketHandler extends BinniePacketHandler
    {
        public PacketHandler() {
            super(ExtraBees.instance);
        }
    }
}
