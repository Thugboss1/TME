// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileRaintank;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryRaintank extends InventoryAdapterTile<TileRaintank>
{
    public static final short SLOT_RESOURCE = 0;
    public static final short SLOT_PRODUCT = 1;
    
    public InventoryRaintank(final TileRaintank raintank) {
        super(raintank, 3, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(itemStack);
            if (fluidHandler != null) {
                return fluidHandler.fill(new FluidStack(FluidRegistry.WATER, Integer.MAX_VALUE), false) > 0;
            }
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 1;
    }
}
