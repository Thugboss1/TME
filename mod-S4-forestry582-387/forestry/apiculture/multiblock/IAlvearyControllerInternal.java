// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.api.climate.IClimateListener;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.network.IStreamableGui;
import forestry.core.owner.IOwnedTile;
import forestry.core.tiles.IClimatised;
import forestry.core.multiblock.IMultiblockControllerInternal;
import forestry.api.multiblock.IAlvearyController;

public interface IAlvearyControllerInternal extends IAlvearyController, IMultiblockControllerInternal, IClimatised, IOwnedTile, IStreamableGui
{
    IInventoryAdapter getInternalInventory();
    
    IClimateListener getClimateListener();
    
    int getHealthScaled(final int p0);
}
