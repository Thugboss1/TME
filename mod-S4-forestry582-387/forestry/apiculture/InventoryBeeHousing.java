// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import forestry.core.utils.SlotUtil;
import net.minecraft.util.EnumFacing;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.core.inventory.InventoryAdapterRestricted;

public class InventoryBeeHousing extends InventoryAdapterRestricted implements IBeeHousingInventory
{
    public static final int SLOT_QUEEN = 0;
    public static final int SLOT_DRONE = 1;
    public static final int SLOT_PRODUCT_1 = 2;
    public static final int SLOT_PRODUCT_COUNT = 7;
    
    public InventoryBeeHousing(final int size) {
        super(size, "Items");
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        final EnumBeeType beeType = BeeManager.beeRoot.getType(itemStack);
        if (slotIndex == 0) {
            return beeType == EnumBeeType.QUEEN || beeType == EnumBeeType.PRINCESS;
        }
        return slotIndex == 1 && beeType == EnumBeeType.DRONE;
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack itemstack, final EnumFacing side) {
        return super.func_180461_b(slotIndex, itemstack, side) && SlotUtil.isSlotInRange(slotIndex, 2, 7);
    }
    
    @Override
    public final ItemStack getQueen() {
        return this.func_70301_a(0);
    }
    
    @Override
    public final ItemStack getDrone() {
        return this.func_70301_a(1);
    }
    
    @Override
    public final void setQueen(final ItemStack itemstack) {
        this.func_70299_a(0, itemstack);
    }
    
    @Override
    public final void setDrone(final ItemStack itemstack) {
        this.func_70299_a(1, itemstack);
    }
    
    @Override
    public final boolean addProduct(final ItemStack product, final boolean all) {
        return InventoryUtil.tryAddStack((IInventory)this, product, 2, 7, all, true);
    }
}
