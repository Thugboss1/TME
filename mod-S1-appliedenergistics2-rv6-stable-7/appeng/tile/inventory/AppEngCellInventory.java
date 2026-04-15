// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.inventory;

import appeng.api.storage.ICellInventory;
import net.minecraft.item.ItemStack;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.storage.ICellInventoryHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public class AppEngCellInventory implements IItemHandlerModifiable
{
    private final AppEngInternalInventory inv;
    private final ICellInventoryHandler[] handlerForSlot;
    
    public AppEngCellInventory(final IAEAppEngInventory host, final int slots) {
        this.inv = new AppEngInternalInventory(host, slots, 1);
        this.handlerForSlot = new ICellInventoryHandler[slots];
    }
    
    public void setHandler(final int slot, final ICellInventoryHandler handler) {
        this.handlerForSlot[slot] = handler;
    }
    
    public void setFilter(final IAEItemFilter filter) {
        this.inv.setFilter(filter);
    }
    
    public void setStackInSlot(final int slot, final ItemStack stack) {
        this.persist(slot);
        this.inv.setStackInSlot(slot, stack);
        this.cleanup(slot);
    }
    
    public int getSlots() {
        return this.inv.getSlots();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        this.persist(slot);
        return this.inv.getStackInSlot(slot);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        this.persist(slot);
        final ItemStack ret = this.inv.insertItem(slot, stack, simulate);
        this.cleanup(slot);
        return ret;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        this.persist(slot);
        final ItemStack ret = this.inv.extractItem(slot, amount, simulate);
        this.cleanup(slot);
        return ret;
    }
    
    public int getSlotLimit(final int slot) {
        return this.inv.getSlotLimit(slot);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.inv.isItemValid(slot, stack);
    }
    
    public void persist() {
        for (int i = 0; i < this.getSlots(); ++i) {
            this.persist(i);
        }
    }
    
    private void persist(final int slot) {
        if (this.handlerForSlot[slot] != null) {
            final ICellInventory ci = this.handlerForSlot[slot].getCellInv();
            if (ci != null) {
                ci.persist();
            }
        }
    }
    
    private void cleanup(final int slot) {
        if (this.handlerForSlot[slot] != null) {
            final ICellInventory ci = this.handlerForSlot[slot].getCellInv();
            if (ci == null || ci.getItemStack() != this.inv.getStackInSlot(slot)) {
                this.handlerForSlot[slot] = null;
            }
        }
    }
}
