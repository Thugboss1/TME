// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import javax.annotation.Nullable;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class ComponentType extends IForgeRegistryEntry.Impl<ComponentType>
{
    @Nullable
    public abstract String requiresModid();
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ComponentType that = (ComponentType)o;
        return this.getRegistryName().equals((Object)that.getRegistryName());
    }
    
    public int hashCode() {
        return this.getRegistryName().hashCode();
    }
}
