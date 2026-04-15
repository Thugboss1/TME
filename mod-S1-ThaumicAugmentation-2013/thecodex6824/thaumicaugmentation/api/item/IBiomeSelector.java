// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraft.util.ResourceLocation;

public interface IBiomeSelector
{
    public static final ResourceLocation EMPTY = new ResourceLocation("thaumicaugmentation", "biome_empty");
    public static final ResourceLocation RESET = new ResourceLocation("thaumicaugmentation", "biome_reset");
    
    ResourceLocation getBiomeID();
    
    void setBiomeID(final ResourceLocation p0);
}
