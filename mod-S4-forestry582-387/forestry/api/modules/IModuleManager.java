// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.modules;

import java.util.Collection;
import net.minecraft.util.ResourceLocation;

public interface IModuleManager
{
    default boolean isModuleEnabled(final String containerID, final String moduleID) {
        return this.isModuleEnabled(new ResourceLocation(containerID, moduleID));
    }
    
    boolean isModuleEnabled(final ResourceLocation p0);
    
    void registerContainers(final IModuleContainer... p0);
    
    Collection<IModuleContainer> getContainers();
}
