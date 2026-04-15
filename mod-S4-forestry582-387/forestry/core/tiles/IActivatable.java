// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraft.util.math.BlockPos;

public interface IActivatable
{
    BlockPos getCoordinates();
    
    boolean isActive();
    
    void setActive(final boolean p0);
}
