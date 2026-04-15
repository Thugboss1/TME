// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world.capability;

import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;

public interface IFractureLocations
{
    void setChunk(final Chunk p0);
    
    boolean hasFracture();
    
    void addFractureLocation(final BlockPos p0);
    
    void removeFractureLocation(final BlockPos p0);
    
    Collection<BlockPos> getFractureLocations();
}
