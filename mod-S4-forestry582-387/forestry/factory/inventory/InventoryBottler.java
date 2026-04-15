// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidUtil;
import forestry.core.fluids.FluidHelper;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileBottler;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryBottler extends InventoryAdapterTile<TileBottler>
{
    public static final short SLOT_INPUT_FULL_CONTAINER = 0;
    public static final short SLOT_INPUT_EMPTY_CONTAINER = 1;
    public static final short SLOT_EMPTYING_PROCESSING = 2;
    public static final short SLOT_FILLING_PROCESSING = 3;
    public static final short SLOT_OUTPUT_EMPTY_CONTAINER = 4;
    public static final short SLOT_OUTPUT_FULL_CONTAINER = 5;
    
    public InventoryBottler(final TileBottler tileBottler) {
        super(tileBottler, 6, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 1) {
            return FluidHelper.isFillableContainerWithRoom(itemStack);
        }
        if (slotIndex == 0) {
            final FluidStack fluidStack = FluidUtil.getFluidContained(itemStack);
            return fluidStack != null && FluidRegistry.isFluidRegistered(fluidStack.getFluid());
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 4 || slotIndex == 5;
    }
}
