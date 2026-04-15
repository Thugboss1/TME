// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import forestry.core.fluids.ITankManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.farming.gui.IFarmLedgerDelegate;
import forestry.core.network.IStreamableGui;
import forestry.core.owner.IOwnedTile;
import forestry.core.tiles.IClimatised;
import forestry.core.circuits.ISocketable;
import forestry.core.multiblock.IMultiblockControllerInternal;
import forestry.api.multiblock.IFarmController;

public interface IFarmControllerInternal extends IFarmController, IMultiblockControllerInternal, ISocketable, IClimatised, IOwnedTile, IStreamableGui
{
    IFarmLedgerDelegate getFarmLedgerDelegate();
    
    IInventoryAdapter getInternalInventory();
    
    ITankManager getTankManager();
}
