// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees;

import binnie.core.AbstractMod;
import binnie.core.network.BinniePacketHandler;
import binnie.core.proxy.IProxyCore;
import binnie.extratrees.gui.ExtraTreesGUID;
import binnie.core.gui.IBinnieGUID;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import binnie.genetics.api.analyst.IAnalystManager;
import net.minecraftforge.oredict.OreDictionary;
import binnie.core.BinnieCore;
import binnie.extratrees.liquid.Juice;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.ErrorStateRegistry;
import binnie.extratrees.machines.ExtraTreesErrorCode;
import binnie.genetics.api.analyst.IProducePlugin;
import binnie.extratrees.genetics.gui.analyst.TreeProducePlugin;
import binnie.extratrees.genetics.gui.analyst.ButterflyAnalystPagePlugin;
import binnie.genetics.api.analyst.IAnalystPagePlugin;
import binnie.extratrees.genetics.gui.analyst.TreeAnalystPagePlugin;
import binnie.genetics.api.GeneticsApi;
import binnie.core.Binnie;
import binnie.extratrees.genetics.MothBreedingSystem;
import forestry.api.lepidopterology.ButterflyManager;
import binnie.core.modules.IConfigHandler;
import binnie.extratrees.config.ConfigurationMain;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import binnie.extratrees.modules.ModuleWood;
import net.minecraftforge.common.MinecraftForge;
import binnie.core.api.genetics.IBreedingSystem;
import net.minecraftforge.fml.common.SidedProxy;
import binnie.extratrees.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;
import binnie.core.modules.BlankModuleContainer;

@Mod(modid = "extratrees", name = "Binnie's Extra Trees", version = "2.5.1.203", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:binniecore;after:binniedesign;")
public class ExtraTrees extends BlankModuleContainer
{
    @Mod.Instance("extratrees")
    public static ExtraTrees instance;
    @SidedProxy(clientSide = "binnie.extratrees.proxy.ProxyClient", serverSide = "binnie.extratrees.proxy.ProxyServer")
    public static Proxy proxy;
    public static IBreedingSystem mothBreedingSystem;
    
    public ExtraTrees() {
        MinecraftForge.EVENT_BUS.register((Object)ModuleWood.class);
    }
    
    @Mod.EventHandler
    @Override
    public void preInit(final FMLPreInitializationEvent evt) {
        this.container.registerConfigHandler(new ConfigurationMain(this.container));
        super.preInit(evt);
        if (ButterflyManager.butterflyRoot != null) {
            ExtraTrees.mothBreedingSystem = new MothBreedingSystem();
            Binnie.GENETICS.registerBreedingSystem(ExtraTrees.mothBreedingSystem);
        }
        final IAnalystManager analystManager = GeneticsApi.analystManager;
        if (analystManager != null) {
            analystManager.registerAnalystPagePlugin(new TreeAnalystPagePlugin());
            analystManager.registerAnalystPagePlugin(new ButterflyAnalystPagePlugin());
            analystManager.registerProducePlugin(new TreeProducePlugin());
        }
        for (final ExtraTreesErrorCode errorCode : ExtraTreesErrorCode.values()) {
            ErrorStateRegistry.registerErrorState(errorCode);
        }
        for (final Juice juice : Juice.values()) {
            OreDictionary.registerOre(juice.getOreDict(), BinnieCore.getGlassBottle().getContainer(juice.getType()));
        }
    }
    
    @Mod.EventHandler
    @Override
    public void init(final FMLInitializationEvent evt) {
        super.init(evt);
    }
    
    @Mod.EventHandler
    @Override
    public void postInit(final FMLPostInitializationEvent evt) {
        super.postInit(evt);
    }
    
    @Override
    protected void registerModules() {
    }
    
    @Override
    public IBinnieGUID[] getGUIDs() {
        return ExtraTreesGUID.values();
    }
    
    @Override
    public Class<?>[] getConfigs() {
        return new Class[] { ConfigurationMain.class };
    }
    
    @Override
    public String getChannel() {
        return "ET";
    }
    
    @Override
    public IProxyCore getProxy() {
        return ExtraTrees.proxy;
    }
    
    @Override
    public String getModId() {
        return "extratrees";
    }
    
    @Override
    protected Class<? extends BinniePacketHandler> getPacketHandler() {
        return PacketHandler.class;
    }
    
    @Override
    public boolean isAvailable() {
        return BinnieCore.isExtraTreesActive();
    }
    
    public static class PacketHandler extends BinniePacketHandler
    {
        public PacketHandler() {
            super(ExtraTrees.instance);
        }
    }
}
