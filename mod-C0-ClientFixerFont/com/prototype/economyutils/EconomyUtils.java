// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils;

import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import com.prototype.economyutils.common.network.NetworkManager;
import net.minecraftforge.fml.common.SidedProxy;
import com.prototype.economyutils.common.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "economyutils", name = "EconomyUtils", version = "1.0")
public final class EconomyUtils
{
    public static final String MOD_ID = "economyutils";
    public static final String MOD_NAME = "EconomyUtils";
    public static final String MOD_VERSION = "1.0";
    @Mod.Instance("economyutils")
    public static EconomyUtils INSTANCE;
    @SidedProxy(clientSide = "com.prototype.economyutils.side.client.proxy.ClientProxy", serverSide = "com.prototype.economyutils.side.server.proxy.ServerProxy")
    private static Proxy proxy;
    @SidedProxy(clientSide = "com.prototype.economyutils.side.client.network.ClientNetworkManager", serverSide = "com.prototype.economyutils.side.server.network.ServerNetworkManager")
    public static NetworkManager networkManager;
    private static Logger logger;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        EconomyUtils.logger = event.getModLog();
        EconomyUtils.networkManager.initialize();
        EconomyUtils.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void onServerStopping(final FMLServerStoppingEvent event) {
        EconomyUtils.proxy.onServerStopping(event);
    }
    
    public static Proxy getProxy() {
        return EconomyUtils.proxy;
    }
    
    public static NetworkManager getNetworkManager() {
        return EconomyUtils.networkManager;
    }
    
    public static Logger getLogger() {
        return EconomyUtils.logger;
    }
}
