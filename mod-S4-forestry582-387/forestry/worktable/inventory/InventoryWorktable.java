// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.inventory;

import forestry.core.utils.SlotUtil;
import net.minecraft.item.ItemStack;
import forestry.worktable.tiles.TileWorktable;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryWorktable extends InventoryAdapterTile<TileWorktable>
{
    public static final short SLOT_INVENTORY_1 = 0;
    public static final short SLOT_INVENTORY_COUNT = 18;
    
    public InventoryWorktable(final TileWorktable worktable) {
        super(worktable, 18, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return SlotUtil.isSlotInRange(slotIndex, 0, 18);
    }
}
