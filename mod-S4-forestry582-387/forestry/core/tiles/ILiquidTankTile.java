// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import forestry.core.fluids.ITankManager;
import forestry.api.core.ILocatable;

public interface ILiquidTankTile extends ILocatable
{
    ITankManager getTankManager();
}
