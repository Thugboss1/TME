// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore;

import com.brandon3055.brandonscore.network.PacketContributor;
import com.brandon3055.brandonscore.network.PacketTickTime;
import com.brandon3055.brandonscore.network.PacketUpdateMount;
import net.minecraftforge.fml.relauncher.Side;
import com.brandon3055.brandonscore.network.PacketSpawnParticle;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import com.brandon3055.brandonscore.handlers.FileHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import com.brandon3055.brandonscore.command.CommandTPX;
import com.brandon3055.brandonscore.command.BCUtilCommands;
import net.minecraft.command.ICommand;
import com.brandon3055.brandonscore.command.CommandTickTime;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.Loader;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "brandonscore", version = "2.4.20", name = "Brandon's Core", guiFactory = "com.brandon3055.brandonscore.BCGuiFactory", dependencies = "required-after:codechickenlib@[3.2.0,);required-after:redstoneflux;", acceptedMinecraftVersions = "[1.12.2]")
public class BrandonsCore
{
    public static final String MODNAME = "Brandon's Core";
    public static final String MODID = "brandonscore";
    public static final String VERSION = "2.4.20";
    public static final String NET_CHANNEL = "BCPCChannel";
    @Mod.Instance("brandonscore")
    public static BrandonsCore instance;
    @SidedProxy(clientSide = "com.brandon3055.brandonscore.client.ClientProxy", serverSide = "com.brandon3055.brandonscore.CommonProxy")
    public static CommonProxy proxy;
    public static SimpleNetworkWrapper network;
    
    public BrandonsCore() {
        final Logger deLog = LogManager.getLogger("draconicevolution");
        LogHelperBC.info((Object)"Brandon's Core online! Waiting for Draconic Evolution to join the party....");
        if (Loader.isModLoaded("draconicevolution")) {
            deLog.log(Level.INFO, "Draconic Evolution online!");
            LogHelperBC.info((Object)"Hay! There you are! Now lets destroy some worlds!!");
            deLog.log(Level.INFO, "Sounds like fun! Lets get to it!");
        }
        else {
            deLog.log(Level.INFO, "...");
            LogHelperBC.info((Object)"Aww... Im sad now...");
        }
    }
    
    @Mod.EventHandler
    public void serverStart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandTickTime());
        event.registerServerCommand((ICommand)new BCUtilCommands());
        event.registerServerCommand((ICommand)new CommandTPX());
    }
    
    @Mod.EventHandler
    public void serverStop(final FMLServerStoppingEvent event) {
        ProcessHandler.clearHandler();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        FileHandler.init(event);
        ModFeatureParser.parseASMData(event.getAsmData());
        ModConfigParser.parseASMData(event.getAsmData());
        ModConfigParser.loadConfigs(event);
        BrandonsCore.proxy.preInit(event);
        ProcessHandler.init();
        this.registerNetwork();
        BrandonsCore.proxy.registerPacketHandlers();
    }
    
    public void registerNetwork() {
        (BrandonsCore.network = NetworkRegistry.INSTANCE.newSimpleChannel("BCoreNet")).registerMessage((Class)PacketSpawnParticle.Handler.class, (Class)PacketSpawnParticle.class, 0, Side.CLIENT);
        BrandonsCore.network.registerMessage((Class)PacketUpdateMount.Handler.class, (Class)PacketUpdateMount.class, 1, Side.CLIENT);
        BrandonsCore.network.registerMessage((Class)PacketUpdateMount.Handler.class, (Class)PacketUpdateMount.class, 2, Side.SERVER);
        BrandonsCore.network.registerMessage((Class)PacketTickTime.Handler.class, (Class)PacketTickTime.class, 3, Side.CLIENT);
        BrandonsCore.network.registerMessage((Class)PacketContributor.Handler.class, (Class)PacketContributor.class, 4, Side.CLIENT);
        BrandonsCore.network.registerMessage((Class)PacketContributor.Handler.class, (Class)PacketContributor.class, 5, Side.SERVER);
    }
}
