// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.inventory;

import forestry.core.utils.SlotUtil;
import net.minecraft.util.EnumFacing;
import forestry.api.fuels.FuelManager;
import net.minecraft.item.ItemStack;
import forestry.energy.tiles.TileEnginePeat;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryEnginePeat extends InventoryAdapterTile<TileEnginePeat>
{
    public static final short SLOT_FUEL = 0;
    public static final short SLOT_WASTE_1 = 1;
    public static final short SLOT_WASTE_COUNT = 4;
    
    public InventoryEnginePeat(final TileEnginePeat engineCopper) {
        super(engineCopper, 5, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return slotIndex == 0 && FuelManager.copperEngineFuel.containsKey(itemStack);
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slotIndex, 1, 4);
    }
}
