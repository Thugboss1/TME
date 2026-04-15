// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.orb;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BloodOrb extends IForgeRegistryEntry.Impl<BloodOrb>
{
    private final String name;
    private final int tier;
    private final int capacity;
    private final int fillRate;
    @Nullable
    private ModelResourceLocation modelLocation;
    
    public BloodOrb(final String name, final int tier, final int capacity, final int fillRate) {
        this.name = name;
        this.tier = tier;
        this.capacity = capacity;
        this.fillRate = fillRate;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getTier() {
        return this.tier;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public int getFillRate() {
        return this.fillRate;
    }
    
    @Nullable
    public ModelResourceLocation getModelLocation() {
        return this.modelLocation;
    }
    
    public BloodOrb withModel(@Nonnull final ModelResourceLocation modelLocation) {
        this.modelLocation = modelLocation;
        return this;
    }
    
    public String toString() {
        return "BloodOrb{name='" + this.name + '\'' + ", tier=" + this.tier + ", capacity=" + this.capacity + ", owner=" + this.getRegistryName() + '}';
    }
}
