// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import appeng.api.implementations.TransitionResult;
import net.minecraft.world.World;
import appeng.api.util.WorldCoord;
import appeng.api.storage.ISpatialDimension;
import net.minecraft.item.ItemStack;

public interface ISpatialStorageCell
{
    boolean isSpatialStorage(final ItemStack p0);
    
    int getMaxStoredDim(final ItemStack p0);
    
    ISpatialDimension getSpatialDimension();
    
    WorldCoord getStoredSize(final ItemStack p0);
    
    int getStoredDimensionID(final ItemStack p0);
    
    TransitionResult doSpatialTransition(final ItemStack p0, final World p1, final WorldCoord p2, final WorldCoord p3, final int p4);
}
