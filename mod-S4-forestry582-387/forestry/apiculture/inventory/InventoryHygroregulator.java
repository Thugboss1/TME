// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.inventory;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import forestry.apiculture.multiblock.TileAlvearyHygroregulator;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryHygroregulator extends InventoryAdapterTile<TileAlvearyHygroregulator>
{
    public static final short SLOT_INPUT = 0;
    
    public InventoryHygroregulator(final TileAlvearyHygroregulator alvearyHygroregulator) {
        super(alvearyHygroregulator, 1, "CanInv");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return fluid != null && ((TileAlvearyHygroregulator)this.tile).getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
}
