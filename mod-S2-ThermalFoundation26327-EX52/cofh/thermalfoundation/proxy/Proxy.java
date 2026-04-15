// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.proxy;

import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.entity.projectile.EntityBasalzBolt;
import cofh.thermalfoundation.entity.projectile.EntityBlitzBolt;
import cofh.thermalfoundation.entity.projectile.EntityBlizzBolt;
import cofh.thermalfoundation.entity.monster.EntityBasalz;
import cofh.thermalfoundation.entity.monster.EntityBlitz;
import cofh.thermalfoundation.entity.monster.EntityBlizz;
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
    
    public void registerEntities() {
        EntityBlizz.initialize(0);
        EntityBlitz.initialize(1);
        EntityBasalz.initialize(2);
        EntityBlizzBolt.initialize(3);
        EntityBlitzBolt.initialize(4);
        EntityBasalzBolt.initialize(5);
    }
    
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return false;
    }
}
