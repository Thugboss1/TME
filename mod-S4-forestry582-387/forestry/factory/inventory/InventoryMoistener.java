// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import forestry.api.fuels.FuelManager;
import forestry.core.utils.SlotUtil;
import forestry.factory.recipes.MoistenerRecipeManager;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileMoistener;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryMoistener extends InventoryAdapterTile<TileMoistener>
{
    public static final short SLOT_STASH_1 = 0;
    public static final short SLOT_STASH_COUNT = 6;
    public static final short SLOT_RESERVOIR_1 = 6;
    public static final short SLOT_RESERVOIR_COUNT = 3;
    public static final short SLOT_WORKING = 9;
    public static final short SLOT_PRODUCT = 10;
    public static final short SLOT_RESOURCE = 11;
    
    public InventoryMoistener(final TileMoistener moistener) {
        super(moistener, 12, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 11) {
            return MoistenerRecipeManager.isResource(itemStack);
        }
        if (SlotUtil.isSlotInRange(slotIndex, 0, 6)) {
            return FuelManager.moistenerResource.containsKey(itemStack);
        }
        if (slotIndex == 10) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileMoistener)this.tile).getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 10 || (SlotUtil.isSlotInRange(slotIndex, 0, 9) && !FuelManager.moistenerResource.containsKey(itemstack));
    }
}
