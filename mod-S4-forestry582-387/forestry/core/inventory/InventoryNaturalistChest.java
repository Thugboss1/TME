// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;
import forestry.core.tiles.TileNaturalistChest;

public class InventoryNaturalistChest extends InventoryAdapterTile<TileNaturalistChest>
{
    private final ISpeciesRoot speciesRoot;
    
    public InventoryNaturalistChest(final TileNaturalistChest tile, final ISpeciesRoot speciesRoot) {
        super(tile, 125, "Items");
        this.speciesRoot = speciesRoot;
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemstack) {
        return this.speciesRoot.isMember(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return true;
    }
}
