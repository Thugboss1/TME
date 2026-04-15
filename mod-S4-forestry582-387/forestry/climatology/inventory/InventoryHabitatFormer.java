// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.inventory;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import forestry.climatology.tiles.TileHabitatFormer;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryHabitatFormer extends InventoryAdapterTile<TileHabitatFormer>
{
    public static final short SLOT_INPUT = 0;
    
    public InventoryHabitatFormer(final TileHabitatFormer tile) {
        super(tile, 1, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileHabitatFormer)this.tile).getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
}
