// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.proxy;

import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class Proxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)EventHandler.INSTANCE);
    }
    
    public void initialize(final FMLInitializationEvent event) {
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return false;
    }
}
