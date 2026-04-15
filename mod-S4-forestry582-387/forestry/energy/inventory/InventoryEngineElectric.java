// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.inventory;

import ic2.api.item.ElectricItem;
import net.minecraft.item.ItemStack;
import forestry.energy.tiles.TileEngineElectric;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryEngineElectric extends InventoryAdapterTile<TileEngineElectric>
{
    public static final short SLOT_BATTERY = 0;
    
    public InventoryEngineElectric(final TileEngineElectric engineTin) {
        super(engineTin, 1, "electrical");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return slotIndex == 0 && ElectricItem.manager.getCharge(itemStack) > 0.0;
    }
}
