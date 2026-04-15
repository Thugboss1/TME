// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.modules;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import forestry.api.modules.IForestryModule;

public class BlankModule implements IForestryModule
{
    private final ResourceLocation parent;
    
    public BlankModule(final String container, final String module) {
        this.parent = new ResourceLocation(container, module);
    }
    
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)this.parent);
    }
}
