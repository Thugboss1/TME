// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import appeng.util.inv.filter.IAEItemFilter;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public class WrapperFilteredItemHandler implements IItemHandlerModifiable
{
    private final IItemHandler handler;
    private final IAEItemFilter filter;
    
    public WrapperFilteredItemHandler(@Nonnull final IItemHandler handler, @Nonnull final IAEItemFilter filter) {
        this.handler = handler;
        this.filter = filter;
    }
    
    public void setStackInSlot(final int slot, final ItemStack stack) {
        ItemHandlerUtil.setStackInSlot(this.handler, slot, stack);
    }
    
    public int getSlots() {
        return this.handler.getSlots();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return this.handler.getStackInSlot(slot);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (!this.filter.allowInsert(this.handler, slot, stack)) {
            return stack;
        }
        return this.handler.insertItem(slot, stack, simulate);
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (!this.filter.allowExtract(this.handler, slot, amount)) {
            return ItemStack.field_190927_a;
        }
        return this.handler.extractItem(slot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        return this.handler.getSlotLimit(slot);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.filter.allowInsert(this.handler, slot, stack) && this.handler.isItemValid(slot, stack);
    }
}
