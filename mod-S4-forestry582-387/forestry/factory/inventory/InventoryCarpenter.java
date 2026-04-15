// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.utils.SlotUtil;
import forestry.factory.recipes.CarpenterRecipeManager;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileCarpenter;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryCarpenter extends InventoryAdapterTile<TileCarpenter>
{
    public static final int SLOT_BOX = 9;
    public static final int SLOT_PRODUCT = 10;
    public static final int SLOT_PRODUCT_COUNT = 1;
    public static final int SLOT_CAN_INPUT = 11;
    public static final short SLOT_INVENTORY_1 = 12;
    public static final short SLOT_INVENTORY_COUNT = 18;
    
    public InventoryCarpenter(final TileCarpenter carpenter) {
        super(carpenter, 30, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 11) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileCarpenter)this.tile).getTankManager().canFillFluidType(fluid);
        }
        if (slotIndex == 9) {
            return CarpenterRecipeManager.isBox(itemStack);
        }
        return !this.canSlotAccept(11, itemStack) && !this.canSlotAccept(9, itemStack) && SlotUtil.isSlotInRange(slotIndex, 12, 18);
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 10;
    }
}
