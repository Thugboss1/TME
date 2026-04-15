// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import forestry.api.fuels.RainSubstrate;
import forestry.api.fuels.FuelManager;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileMillRainmaker;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryRainmaker extends InventoryAdapterTile<TileMillRainmaker>
{
    private static final int SLOT_SUBSTRATE = 0;
    
    public InventoryRainmaker(final TileMillRainmaker tile) {
        super(tile, 1, "items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0 && FuelManager.rainSubstrate.containsKey(itemStack) && ((TileMillRainmaker)this.tile).charge == 0 && ((TileMillRainmaker)this.tile).progress == 0.0f) {
            final RainSubstrate substrate = FuelManager.rainSubstrate.get(itemStack);
            return (((TileMillRainmaker)this.tile).func_145831_w().func_72896_J() && substrate.isReverse()) || (!((TileMillRainmaker)this.tile).func_145831_w().func_72896_J() && !substrate.isReverse());
        }
        return false;
    }
    
    @Override
    public void func_70299_a(final int slotIndex, final ItemStack itemStack) {
        if (slotIndex == 0) {
            final RainSubstrate substrate = FuelManager.rainSubstrate.get(itemStack);
            if (substrate != null && substrate.getItem().func_77969_a(itemStack)) {
                ((TileMillRainmaker)this.tile).addCharge(substrate);
            }
        }
    }
}
