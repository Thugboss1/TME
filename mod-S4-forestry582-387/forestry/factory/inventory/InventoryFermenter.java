// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.fuels.FuelManager;
import forestry.core.fluids.FluidHelper;
import net.minecraftforge.fluids.FluidUtil;
import forestry.factory.recipes.FermenterRecipeManager;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileFermenter;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryFermenter extends InventoryAdapterTile<TileFermenter>
{
    public static final short SLOT_RESOURCE = 0;
    public static final short SLOT_FUEL = 1;
    public static final short SLOT_CAN_OUTPUT = 2;
    public static final short SLOT_CAN_INPUT = 3;
    public static final short SLOT_INPUT = 4;
    
    public InventoryFermenter(final TileFermenter fermenter) {
        super(fermenter, 5, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            return FermenterRecipeManager.isResource(itemStack);
        }
        if (slotIndex == 4) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileFermenter)this.tile).getTankManager().canFillFluidType(fluid);
        }
        if (slotIndex == 3) {
            return FluidHelper.isFillableContainerWithRoom(itemStack);
        }
        return slotIndex == 1 && FuelManager.fermenterFuel.containsKey(itemStack);
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return slotIndex == 2;
    }
}
