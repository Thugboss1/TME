// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany;

import binnie.core.AbstractMod;
import binnie.core.BinnieCore;
import binnie.core.network.BinniePacketHandler;
import binnie.core.proxy.IProxyCore;
import binnie.botany.network.PacketID;
import binnie.core.network.IPacketID;
import binnie.botany.gui.BotanyGUI;
import binnie.core.gui.IBinnieGUID;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import binnie.genetics.api.acclimatiser.IAcclimatiserManager;
import binnie.genetics.api.analyst.IAnalystManager;
import binnie.genetics.api.acclimatiser.IToleranceType;
import binnie.botany.genetics.TolerancePh;
import forestry.api.genetics.IChromosomeType;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.api.core.ForestryAPI;
import binnie.genetics.api.analyst.IAnalystPagePlugin;
import binnie.botany.genetics.gui.analyst.FlowerAnalystPagePlugin;
import binnie.genetics.api.GeneticsApi;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import binnie.botany.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;
import binnie.core.modules.BlankModuleContainer;

@Mod(modid = "botany", name = "Binnie's Botany", version = "2.5.1.203", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:binniecore;after:genetics;after:binniedesign;")
public class Botany extends BlankModuleContainer
{
    public static final float AGE_CHANCE = 0.2f;
    @Mod.Instance("botany")
    public static Botany instance;
    @SidedProxy(clientSide = "binnie.botany.proxy.ProxyClient", serverSide = "binnie.botany.proxy.ProxyServer")
    public static Proxy proxy;
    
    @Mod.EventHandler
    @Override
    public void preInit(final FMLPreInitializationEvent evt) {
        super.preInit(evt);
        final IAnalystManager analystManager = GeneticsApi.analystManager;
        if (analystManager != null) {
            analystManager.registerAnalystPagePlugin(new FlowerAnalystPagePlugin());
        }
        if (ForestryAPI.moduleManager.isModuleEnabled("botany", "botany.flowers")) {
            final IAcclimatiserManager acclimatiserManager = GeneticsApi.acclimatiserManager;
            if (acclimatiserManager != null) {
                acclimatiserManager.addTolerance((IChromosomeType)EnumFlowerChromosome.HUMIDITY_TOLERANCE, acclimatiserManager.getHumidityToleranceType());
                acclimatiserManager.addTolerance((IChromosomeType)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, acclimatiserManager.getTemperatureToleranceType());
                acclimatiserManager.addTolerance((IChromosomeType)EnumFlowerChromosome.PH_TOLERANCE, new TolerancePh());
            }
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
        return BotanyGUI.values();
    }
    
    @Override
    public Class<?>[] getConfigs() {
        return new Class[0];
    }
    
    @Override
    public IPacketID[] getPacketIDs() {
        return PacketID.values();
    }
    
    @Override
    public IProxyCore getProxy() {
        return Botany.proxy;
    }
    
    @Override
    public String getChannel() {
        return "BOT";
    }
    
    @Override
    public String getModId() {
        return "botany";
    }
    
    @Override
    protected Class<? extends BinniePacketHandler> getPacketHandler() {
        return PacketHandler.class;
    }
    
    @Override
    public boolean isAvailable() {
        return BinnieCore.isBotanyActive();
    }
    
    public static class PacketHandler extends BinniePacketHandler
    {
        public PacketHandler() {
            super(Botany.instance);
        }
    }
}
