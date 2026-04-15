// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.modules;

import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.Configuration;
import java.util.Set;
import java.io.File;

public interface IModuleContainer
{
    String getID();
    
    File getConfigFolder();
    
    void enableModule(final String p0);
    
    boolean isModuleEnabled(final String p0);
    
    Set<Module> getLoadedModules();
    
    Set<Module> getUnloadedModules();
    
    boolean isAvailable();
    
    Configuration getModulesConfig();
    
    void registerConfigHandler(final IConfigHandler p0);
    
    void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent p0);
}
