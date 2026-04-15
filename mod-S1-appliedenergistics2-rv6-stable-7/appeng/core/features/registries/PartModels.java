// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import java.util.Collection;
import java.util.HashSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import appeng.api.parts.IPartModels;

public class PartModels implements IPartModels
{
    private final Set<ResourceLocation> models;
    private boolean initialized;
    
    public PartModels() {
        this.models = new HashSet<ResourceLocation>();
        this.initialized = false;
    }
    
    @Override
    public void registerModels(final Collection<ResourceLocation> partModels) {
        if (this.initialized) {
            throw new IllegalStateException("Cannot register models after the pre-initialization phase!");
        }
        this.models.addAll(partModels);
    }
    
    public Set<ResourceLocation> getModels() {
        return this.models;
    }
    
    public void setInitialized(final boolean initialized) {
        this.initialized = initialized;
    }
}
