// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.inventory;

import forestry.core.utils.SlotUtil;
import net.minecraft.util.EnumFacing;
import forestry.factory.recipes.CentrifugeRecipeManager;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileCentrifuge;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryCentrifuge extends InventoryAdapterTile<TileCentrifuge>
{
    public static final int SLOT_RESOURCE = 0;
    public static final int SLOT_PRODUCT_1 = 1;
    public static final int SLOT_PRODUCT_COUNT = 9;
    
    public InventoryCentrifuge(final TileCentrifuge centrifuge) {
        super(centrifuge, 10, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return slotIndex == 0 && CentrifugeRecipeManager.findMatchingRecipe(itemStack) != null;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slotIndex, 1, 9);
    }
}
