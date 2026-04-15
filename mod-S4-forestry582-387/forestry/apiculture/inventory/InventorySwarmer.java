// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.inventory;

import forestry.core.utils.ItemStackUtil;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import forestry.apiculture.multiblock.TileAlvearySwarmer;
import forestry.core.inventory.InventoryAdapterTile;

public class InventorySwarmer extends InventoryAdapterTile<TileAlvearySwarmer>
{
    public InventorySwarmer(final TileAlvearySwarmer alvearySwarmer) {
        super(alvearySwarmer, 4, "SwarmInv");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return ItemStackUtil.containsItemStack(BeeManager.inducers.keySet(), itemStack);
    }
}
