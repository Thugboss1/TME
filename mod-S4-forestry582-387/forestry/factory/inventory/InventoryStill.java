// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import forestry.core.fluids.FluidHelper;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileStill;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryStill extends InventoryAdapterTile<TileStill>
{
    public static final short SLOT_PRODUCT = 0;
    public static final short SLOT_RESOURCE = 1;
    public static final short SLOT_CAN = 2;
    
    public InventoryStill(final TileStill still) {
        super(still, 3, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 1) {
            return FluidHelper.isFillableEmptyContainer(itemStack);
        }
        if (slotIndex == 2) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileStill)this.tile).getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 0;
    }
}
