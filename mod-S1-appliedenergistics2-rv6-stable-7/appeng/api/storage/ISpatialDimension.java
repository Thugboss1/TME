// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ISpatialDimension
{
    World getWorld();
    
    int createNewCellDimension(final BlockPos p0, final int p1);
    
    void deleteCellDimension(final int p0);
    
    boolean isCellDimension(final int p0);
    
    int getCellDimensionOwner(final int p0);
    
    BlockPos getCellDimensionOrigin(final int p0);
    
    BlockPos getCellContentSize(final int p0);
}
