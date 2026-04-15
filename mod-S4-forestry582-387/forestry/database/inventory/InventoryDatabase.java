// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.inventory;

import net.minecraft.util.EnumFacing;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.item.ItemStack;
import forestry.database.tiles.TileDatabase;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryDatabase extends InventoryAdapterTile<TileDatabase>
{
    public InventoryDatabase(final TileDatabase tile) {
        super(tile, 136, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, ItemStack itemStack) {
        itemStack = GeneticsUtil.convertToGeneticEquivalent(itemStack);
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(itemStack);
        return speciesRoot != null;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return super.func_180461_b(slotIndex, stack, side);
    }
}
