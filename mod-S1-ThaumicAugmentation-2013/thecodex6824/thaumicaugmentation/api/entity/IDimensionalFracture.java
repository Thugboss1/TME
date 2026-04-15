// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import javax.annotation.Nullable;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;

public interface IDimensionalFracture
{
    void setLinkedPosition(final BlockPos p0);
    
    BlockPos getLinkedPosition();
    
    void setLinkedDimension(final int p0);
    
    int getLinkedDimension();
    
    void setLinkLocated();
    
    void setLinkLocated(final boolean p0);
    
    boolean wasLinkLocated();
    
    void setLinkInvalid();
    
    void setLinkInvalid(final boolean p0);
    
    boolean isLinkInvalid();
    
    void open();
    
    void open(final boolean p0);
    
    int getOpeningDuration();
    
    void close();
    
    boolean isOpening();
    
    boolean isOpen();
    
    long getTimeOpened();
    
    @Nullable
    Biome getDestinationBiome();
    
    void setDestinationBiome(@Nullable final Biome p0);
}
