// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "scannable", version = "1.6.3.24", name = "Scannable", useMetadata = true, acceptedMinecraftVersions = "[1.12.2]")
public final class Scannable
{
    @Mod.Instance("scannable")
    public static Scannable instance;
    @SidedProxy(clientSide = "li.cil.scannable.client.ProxyClient", serverSide = "li.cil.scannable.server.ProxyServer")
    public static ProxyCommon proxy;
    private static Logger log;
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        Scannable.log = event.getModLog();
        Scannable.proxy.onPreInit(event);
    }
    
    @Mod.EventHandler
    public void onInit(final FMLInitializationEvent event) {
        Scannable.proxy.onInit(event);
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent event) {
        Scannable.proxy.onPostInit(event);
    }
    
    public static Logger getLog() {
        return Scannable.log;
    }
}
