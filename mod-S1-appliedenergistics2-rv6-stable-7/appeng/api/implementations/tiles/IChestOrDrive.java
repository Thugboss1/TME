// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.tiles;

import appeng.api.util.IOrientable;
import appeng.api.networking.IGridHost;
import appeng.api.storage.ICellContainer;

public interface IChestOrDrive extends ICellContainer, IGridHost, IOrientable
{
    int getCellCount();
    
    int getCellStatus(final int p0);
    
    boolean isPowered();
    
    boolean isCellBlinking(final int p0);
}
