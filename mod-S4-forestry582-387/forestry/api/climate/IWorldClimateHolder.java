// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import net.minecraft.util.math.BlockPos;

public interface IWorldClimateHolder
{
    IClimateState getClimate(final long p0);
    
    int getRange(final long p0);
    
    boolean isCircular(final long p0);
    
    void addTransformer(final long p0, final long p1);
    
    void removeTransformer(final long p0, final long p1);
    
    void updateTransformer(final IClimateTransformer p0);
    
    void removeTransformer(final IClimateTransformer p0);
    
    IClimateState getState(final BlockPos p0);
    
    long getLastUpdate(final BlockPos p0);
    
    long getLastUpdate(final long p0);
    
    boolean isPositionInTransformerRange(final long p0, final Position2D p1);
    
    boolean hasTransformers(final BlockPos p0);
}
