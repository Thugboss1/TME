// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics;

import binnie.core.BinnieCore;
import binnie.core.network.BinniePacketHandler;
import binnie.core.proxy.IProxyCore;
import binnie.genetics.core.GeneticsPacket;
import binnie.core.network.IPacketID;
import binnie.genetics.core.GeneticsGUI;
import binnie.core.gui.IBinnieGUID;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.ErrorStateRegistry;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.genetics.api.analyst.IProducePlugin;
import binnie.genetics.gui.analyst.GeneticsProducePlugin;
import binnie.genetics.machine.acclimatiser.AcclimatiserManager;
import binnie.genetics.api.GeneticsApi;
import binnie.genetics.gui.analyst.AnalystManager;
import binnie.genetics.machine.sequencer.Sequencer;
import binnie.genetics.core.GeneticsTexture;
import binnie.core.AbstractMod;
import net.minecraft.item.Item;
import binnie.genetics.item.ItemPunnettSquare;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.Binnie;
import binnie.genetics.genetics.TreeBreedingSystem;
import forestry.api.arboriculture.TreeManager;
import binnie.genetics.config.IConfigurable;
import binnie.genetics.config.ConfigurationMain;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.google.common.base.Preconditions;
import binnie.genetics.config.ConfigHandler;
import binnie.genetics.gui.Icons;
import binnie.genetics.api.acclimatiser.IAcclimatiserManager;
import javax.annotation.Nullable;
import binnie.genetics.api.analyst.IAnalystManager;
import net.minecraftforge.fml.common.SidedProxy;
import binnie.genetics.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;
import binnie.core.modules.BlankModuleContainer;

@Mod(modid = "genetics", name = "Binnie's Genetics", version = "2.5.1.203", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:binniecore")
public class Genetics extends BlankModuleContainer
{
    @Mod.Instance("genetics")
    public static Genetics instance;
    @SidedProxy(clientSide = "binnie.genetics.proxy.ProxyClient", serverSide = "binnie.genetics.proxy.ProxyServer")
    public static Proxy proxy;
    @Nullable
    private static IAnalystManager analystManager;
    @Nullable
    private static IAcclimatiserManager acclimatiserManager;
    @Nullable
    private static Icons icons;
    public static ConfigHandler configHandler;
    
    public static IAnalystManager getAnalystManager() {
        Preconditions.checkNotNull((Object)Genetics.analystManager);
        return Genetics.analystManager;
    }
    
    public static IAcclimatiserManager getAcclimatiserManager() {
        Preconditions.checkNotNull((Object)Genetics.acclimatiserManager);
        return Genetics.acclimatiserManager;
    }
    
    public static Icons getIcons() {
        Preconditions.checkNotNull((Object)Genetics.icons);
        return Genetics.icons;
    }
    
    @Mod.EventHandler
    @Override
    public void preInit(final FMLPreInitializationEvent evt) {
        final File configFile = new File(evt.getModConfigurationDirectory(), "forestry/genetics/main.conf");
        (Genetics.configHandler = new ConfigHandler(configFile)).addConfigurable(new ConfigurationMain());
        if (TreeManager.treeRoot != null) {
            final TreeBreedingSystem treeBreedingSystem = new TreeBreedingSystem();
            Binnie.GENETICS.registerBreedingSystem(treeBreedingSystem);
        }
        Genetics.proxy.registerItem(new ItemPunnettSquare());
        super.preInit(evt);
        GeneticsTexture.dnaIcon = Binnie.RESOURCE.getItemSprite(Genetics.instance, "dna");
        Sequencer.fxSeqA = Binnie.RESOURCE.getBlockSprite(Genetics.instance, "fx/sequencer.a");
        Sequencer.fxSeqG = Binnie.RESOURCE.getBlockSprite(Genetics.instance, "fx/sequencer.g");
        Sequencer.fxSeqT = Binnie.RESOURCE.getBlockSprite(Genetics.instance, "fx/sequencer.t");
        Sequencer.fxSeqC = Binnie.RESOURCE.getBlockSprite(Genetics.instance, "fx/sequencer.c");
        final AnalystManager analystManager = new AnalystManager();
        Genetics.analystManager = (GeneticsApi.analystManager = analystManager);
        final AcclimatiserManager acclimatiserManager = new AcclimatiserManager();
        Genetics.acclimatiserManager = (GeneticsApi.acclimatiserManager = acclimatiserManager);
        analystManager.registerProducePlugin(new GeneticsProducePlugin());
        Genetics.icons = new Icons();
        for (final GeneticsErrorCode errorCode : GeneticsErrorCode.values()) {
            ErrorStateRegistry.registerErrorState(errorCode);
        }
    }
    
    @Mod.EventHandler
    @Override
    public void init(final FMLInitializationEvent evt) {
        super.init(evt);
        Genetics.configHandler.reload(true);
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
        return GeneticsGUI.values();
    }
    
    @Override
    public IPacketID[] getPacketIDs() {
        return GeneticsPacket.values();
    }
    
    @Override
    public String getChannel() {
        return "GEN";
    }
    
    @Override
    public IProxyCore getProxy() {
        return Genetics.proxy;
    }
    
    @Override
    public String getModId() {
        return "genetics";
    }
    
    @Override
    protected Class<? extends BinniePacketHandler> getPacketHandler() {
        return PacketHandler.class;
    }
    
    @Override
    public boolean isAvailable() {
        return BinnieCore.isGeneticsActive();
    }
    
    public static class PacketHandler extends BinniePacketHandler
    {
        public PacketHandler() {
            super(Genetics.instance);
        }
    }
}
