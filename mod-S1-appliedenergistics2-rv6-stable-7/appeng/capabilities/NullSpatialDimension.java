// 
// Decompiled by Procyon v0.6.0
// 

package appeng.capabilities;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import appeng.api.storage.ISpatialDimension;

class NullSpatialDimension implements ISpatialDimension
{
    @Override
    public int createNewCellDimension(final BlockPos size, final int owner) {
        return -1;
    }
    
    @Override
    public void deleteCellDimension(final int cellStorageId) {
    }
    
    @Override
    public int getCellDimensionOwner(final int cellStorageId) {
        return -1;
    }
    
    @Override
    public BlockPos getCellDimensionOrigin(final int cellStorageId) {
        return null;
    }
    
    @Override
    public World getWorld() {
        return null;
    }
    
    @Override
    public boolean isCellDimension(final int cellDimID) {
        return false;
    }
    
    @Override
    public BlockPos getCellContentSize(final int cellDimId) {
        return null;
    }
}
