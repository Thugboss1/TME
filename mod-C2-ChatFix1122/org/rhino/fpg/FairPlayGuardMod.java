// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.rhino.fpg.common.network.NetworkManager;
import net.minecraftforge.fml.common.SidedProxy;
import org.rhino.fpg.common.Proxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(name = "FPG", modid = "fpg", version = "1.12.2")
public class FairPlayGuardMod
{
    @Mod.Instance
    private static FairPlayGuardMod instance;
    private static Logger logger;
    @SidedProxy(clientSide = "org.rhino.fpg.side.client.CProxy", serverSide = "org.rhino.fpg.side.server.SProxy")
    private static Proxy proxy;
    @SidedProxy(clientSide = "org.rhino.fpg.side.client.network.CNetworkManager", serverSide = "org.rhino.fpg.side.server.network.SNetworkManager")
    private static NetworkManager networkManager;
    
    public static FairPlayGuardMod getInstance() {
        return FairPlayGuardMod.instance;
    }
    
    public static Logger getLogger() {
        return FairPlayGuardMod.logger;
    }
    
    public static Proxy getProxy() {
        return FairPlayGuardMod.proxy;
    }
    
    public static NetworkManager getNetworkManager() {
        return FairPlayGuardMod.networkManager;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) throws Exception {
        getNetworkManager().initialize();
        getProxy().preInit(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) throws Exception {
        getProxy().postInit(event);
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) throws Exception {
        getProxy().serverStarting(event);
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartedEvent event) throws Exception {
        getProxy().serverStarted(event);
    }
    
    static {
        FairPlayGuardMod.logger = LogManager.getLogger("FPG");
    }
}
