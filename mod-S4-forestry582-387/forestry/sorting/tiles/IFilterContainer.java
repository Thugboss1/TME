// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.tiles;

import forestry.api.genetics.IFilterLogic;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import forestry.core.tiles.ITitled;
import forestry.api.core.ILocatable;

public interface IFilterContainer extends ILocatable, ITitled
{
    @Nullable
    IInventory getBuffer();
    
    TileEntity getTileEntity();
    
    IFilterLogic getLogic();
}
