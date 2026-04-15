// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine;

import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "libnine", version = "1.2.1", useMetadata = true, acceptedMinecraftVersions = "[1.12.2]")
public class LibNine
{
    @Mod.Instance("libnine")
    public static LibNine INSTANCE;
    @SidedProxy(serverSide = "io.github.phantamanta44.libnine.L9CommonProxy", clientSide = "io.github.phantamanta44.libnine.client.L9ClientProxy")
    public static L9CommonProxy PROXY;
    public static Logger LOGGER;
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        LibNine.LOGGER = event.getModLog();
        LibNine.PROXY.onPreInit(event);
    }
    
    @Mod.EventHandler
    public void onInit(final FMLInitializationEvent event) {
        LibNine.PROXY.onInit(event);
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent event) {
        LibNine.PROXY.onPostInit(event);
    }
    
    @Mod.EventHandler
    public void onLoadComplete(final FMLLoadCompleteEvent event) {
        LibNine.PROXY.onLoadComplete(event);
    }
}
