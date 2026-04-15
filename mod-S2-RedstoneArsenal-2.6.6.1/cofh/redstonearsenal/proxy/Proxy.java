// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.proxy;

import cofh.core.render.IModelRegister;
import cofh.redstonearsenal.entity.projectile.EntityArrowFlux;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class Proxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        this.registerEntities();
    }
    
    public void initialize(final FMLInitializationEvent event) {
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    public void registerEntities() {
        EntityArrowFlux.initialize(0);
    }
    
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return false;
    }
}
