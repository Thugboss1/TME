// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.inventory;

import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.ItemStackUtil;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import forestry.apiculture.multiblock.TileAlvearySieve;
import forestry.core.inventory.InventoryAdapterTile;

public class InventoryAlvearySieve extends InventoryAdapterTile<TileAlvearySieve> implements ISlotPickupWatcher
{
    public static final int SLOT_POLLEN_1 = 0;
    public static final int SLOTS_POLLEN_COUNT = 4;
    public static final int SLOT_SIEVE = 4;
    
    public InventoryAlvearySieve(final TileAlvearySieve alvearySieve) {
        super(alvearySieve, 5, "Items", 1);
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return ItemStackUtil.isIdenticalItem(ModuleCore.getItems().craftingMaterial.getWovenSilk(), itemStack);
    }
    
    public boolean canStorePollen() {
        if (this.func_70301_a(4).func_190926_b()) {
            return false;
        }
        for (int i = 0; i < 4; ++i) {
            if (this.func_70301_a(i).func_190926_b()) {
                return true;
            }
        }
        return false;
    }
    
    public void storePollenStack(final ItemStack itemstack) {
        for (int i = 0; i < 4; ++i) {
            if (this.func_70301_a(i).func_190926_b()) {
                this.func_70299_a(i, itemstack);
                return;
            }
        }
    }
    
    @Override
    public void onTake(final int slotIndex, final EntityPlayer player) {
        if (slotIndex == 4) {
            for (int i = 0; i < 4; ++i) {
                this.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
        else {
            this.func_70299_a(4, ItemStack.field_190927_a);
        }
    }
}
