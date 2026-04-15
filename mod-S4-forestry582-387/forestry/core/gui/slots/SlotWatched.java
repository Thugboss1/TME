// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.watchers.FakeSlotChangeWatcher;
import forestry.core.inventory.watchers.FakeSlotPickupWatcher;
import net.minecraft.inventory.IInventory;
import forestry.core.inventory.watchers.ISlotChangeWatcher;
import forestry.core.inventory.watchers.ISlotPickupWatcher;

public class SlotWatched extends SlotForestry
{
    private ISlotPickupWatcher pickupWatcher;
    private ISlotChangeWatcher changeWatcher;
    
    public SlotWatched(final IInventory inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
        this.pickupWatcher = FakeSlotPickupWatcher.instance;
        this.changeWatcher = FakeSlotChangeWatcher.instance;
    }
    
    public SlotWatched setPickupWatcher(final ISlotPickupWatcher pickupWatcher) {
        this.pickupWatcher = pickupWatcher;
        return this;
    }
    
    public SlotWatched setChangeWatcher(final ISlotChangeWatcher changeWatcher) {
        this.changeWatcher = changeWatcher;
        return this;
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, ItemStack itemStack) {
        itemStack = super.func_190901_a(player, itemStack);
        this.pickupWatcher.onTake(this.getSlotIndex(), player);
        return itemStack;
    }
    
    public void func_75218_e() {
        super.func_75218_e();
        this.changeWatcher.onSlotChanged(this.field_75224_c, this.getSlotIndex());
    }
}
