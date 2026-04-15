// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.inventory;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import forestry.energy.tiles.TileEngineBiogas;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryEngineBiogas extends InventoryAdapterTile<TileEngineBiogas>
{
    public static final short SLOT_CAN = 0;
    
    public InventoryEngineBiogas(final TileEngineBiogas engineBronze) {
        super(engineBronze, 1, "Items");
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            if (fluid != null) {
                return ((TileEngineBiogas)this.tile).getTankManager().canFillFluidType(fluid);
            }
        }
        return false;
    }
}
