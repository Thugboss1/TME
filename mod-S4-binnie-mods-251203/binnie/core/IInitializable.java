// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public interface IInitializable
{
    default void preInit() {
    }
    
    default void init() {
    }
    
    default void postInit() {
    }
    
    default void preInit(final FMLPreInitializationEvent event) {
        this.preInit();
    }
    
    default void init(final FMLInitializationEvent event) {
        this.init();
    }
    
    default void postInit(final FMLPostInitializationEvent event) {
        this.postInit();
    }
}
