// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat;

import net.minecraftforge.common.config.Configuration;

public interface ICompatibilityPlugin
{
    default void handleConfiguration(final Configuration configuration) {
    }
    
    default void preInit() {
    }
    
    default void init() {
    }
    
    default void postInit() {
    }
}
