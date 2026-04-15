// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.inventory;

import forestry.api.mail.IStamps;
import net.minecraft.item.ItemStack;
import forestry.mail.tiles.TileStampCollector;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryStampCollector extends InventoryAdapterTile<TileStampCollector>
{
    public static final short SLOT_FILTER = 0;
    public static final short SLOT_BUFFER_1 = 1;
    public static final short SLOT_BUFFER_COUNT = 27;
    
    public InventoryStampCollector(final TileStampCollector tile) {
        super(tile, 28, "INV");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return itemStack.func_77973_b() instanceof IStamps;
    }
}
