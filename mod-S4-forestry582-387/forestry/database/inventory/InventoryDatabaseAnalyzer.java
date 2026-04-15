// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.inventory;

import net.minecraft.item.Item;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import net.minecraft.item.ItemStack;
import forestry.database.tiles.TileDatabase;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryDatabaseAnalyzer extends InventoryAdapterTile<TileDatabase>
{
    public static final int SLOT_ENERGY = 0;
    
    public InventoryDatabaseAnalyzer(final TileDatabase database) {
        super(database, 1, "AnalyzerItems");
    }
    
    public static boolean isAlyzingFuel(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return false;
        }
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            final Item item = itemstack.func_77973_b();
            return beeItems.honeyDrop == item || beeItems.honeydew == item;
        }
        return false;
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return isAlyzingFuel(itemStack);
    }
}
