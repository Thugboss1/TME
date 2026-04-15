// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.ResourceLocation;

public interface ISundamageRegistry
{
    void addNoSundamageBiome(final ResourceLocation p0);
    
    void addNoSundamageBiome(final Class p0);
    
    void addNoSundamageBiomes(final Biome... p0);
    
    @Deprecated
    boolean getSundamageInBiome(final ResourceLocation p0);
    
    boolean getSundamageInBiome(@Nonnull final Biome p0);
    
    boolean getSundamageInDim(final int p0);
    
    boolean isGettingSundamage(final EntityLivingBase p0);
    
    void specifySundamageForDim(final int p0, final boolean p1);
}
