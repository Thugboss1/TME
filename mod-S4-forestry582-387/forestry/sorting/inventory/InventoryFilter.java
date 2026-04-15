// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import forestry.sorting.tiles.TileGeneticFilter;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryFilter extends InventoryAdapterTile<TileGeneticFilter>
{
    public InventoryFilter(final TileGeneticFilter tile) {
        super(tile, 6, "Items");
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return false;
    }
}
