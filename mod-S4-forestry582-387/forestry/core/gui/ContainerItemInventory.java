// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotLocked;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.inventory.ItemInventory;

public abstract class ContainerItemInventory<I extends ItemInventory> extends ContainerForestry
{
    protected final I inventory;
    
    protected ContainerItemInventory(final I inventory, final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        this.inventory = inventory;
        this.addPlayerInventory(playerInventory, xInv, yInv);
    }
    
    @Override
    protected void addHotbarSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        final ItemStack stackInSlot = playerInventory.func_70301_a(slot);
        if (this.inventory.isParentItemInventory(stackInSlot)) {
            this.func_75146_a(new SlotLocked((IInventory)playerInventory, slot, x, y));
        }
        else {
            this.func_75146_a(new Slot((IInventory)playerInventory, slot, x, y));
        }
    }
    
    @Override
    protected final boolean canAccess(final EntityPlayer player) {
        return this.func_75145_c(player);
    }
    
    public final boolean func_75145_c(final EntityPlayer entityplayer) {
        return this.inventory.func_70300_a(entityplayer);
    }
    
    @Override
    public ItemStack func_184996_a(final int slotId, final int dragType_or_button, final ClickType clickTypeIn, final EntityPlayer player) {
        final ItemStack result = super.func_184996_a(slotId, dragType_or_button, clickTypeIn, player);
        if (slotId > 0) {
            this.inventory.onSlotClick(this.field_75151_b.get(slotId).getSlotIndex(), player);
        }
        return result;
    }
    
    public I getItemInventory() {
        return this.inventory;
    }
}
