// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration;

import net.minecraftforge.fml.common.Loader;

public interface IThEIntegration
{
    void preInit();
    
    void init();
    
    void postInit();
    
    String getModID();
    
    default boolean isLoaded() {
        return Loader.isModLoaded(this.getModID());
    }
    
    default boolean isRequired() {
        return false;
    }
}
