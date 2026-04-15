// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.inventory;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import forestry.energy.tiles.TileEuGenerator;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryGenerator extends InventoryAdapterTile<TileEuGenerator>
{
    public static final short SLOT_CAN = 0;
    
    public InventoryGenerator(final TileEuGenerator generator) {
        super(generator, 1, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            final FluidStack fluid = FluidUtil.getFluidContained(itemStack);
            return ((TileEuGenerator)this.tile).getTankManager().canFillFluidType(fluid);
        }
        return false;
    }
}
