// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.proxy;

import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.entity.projectile.EntityMorb;
import cofh.thermalexpansion.entity.projectile.EntityFlorb;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class Proxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)EventHandler.INSTANCE);
        this.registerEntities();
    }
    
    public void initialize(final FMLInitializationEvent event) {
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    public void onIdRemap() {
    }
    
    public void registerEntities() {
        EntityFlorb.initialize(0);
        EntityMorb.initialize(1);
    }
    
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return false;
    }
}
