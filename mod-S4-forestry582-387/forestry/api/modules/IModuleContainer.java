// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.modules;

import java.util.Collection;
import net.minecraftforge.common.config.Configuration;

public interface IModuleContainer
{
    String getID();
    
    boolean isAvailable();
    
    Configuration getModulesConfig();
    
    boolean isModuleEnabled(final IForestryModule p0);
    
    default void onConfiguredModules(final Collection<IForestryModule> activeModules, final Collection<IForestryModule> unloadedModules) {
    }
}
