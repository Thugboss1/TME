// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.artemis.artemislib.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "artemislib", name = "ArtemisLib", version = "1.0.6", acceptedMinecraftVersions = "[1.12.2]", dependencies = "required-after:forge@[14.23.5.2794,)")
public class Main
{
    @Mod.Instance
    public static Main instance;
    @SidedProxy(clientSide = "com.artemis.artemislib.proxy.ClientProxy", serverSide = "com.artemis.artemislib.proxy.CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Main.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Main.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
    }
}
