// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.helpers.ItemHandlerUtil;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public class WrapperRangeItemHandler implements IItemHandlerModifiable
{
    private final IItemHandler compose;
    private final int minSlot;
    private final int maxSlot;
    
    public WrapperRangeItemHandler(final IItemHandler compose, final int minSlot, final int maxSlotExclusive) {
        this.compose = compose;
        this.minSlot = minSlot;
        this.maxSlot = maxSlotExclusive;
    }
    
    public int getSlots() {
        return this.maxSlot - this.minSlot;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        if (this.checkSlot(slot)) {
            return this.compose.getStackInSlot(slot + this.minSlot);
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (this.checkSlot(slot)) {
            return this.compose.insertItem(slot + this.minSlot, stack, simulate);
        }
        return stack;
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (this.checkSlot(slot)) {
            return this.compose.extractItem(slot + this.minSlot, amount, simulate);
        }
        return ItemStack.field_190927_a;
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        if (this.checkSlot(slot)) {
            ItemHandlerUtil.setStackInSlot(this.compose, slot + this.minSlot, stack);
        }
    }
    
    public int getSlotLimit(final int slot) {
        if (this.checkSlot(slot)) {
            return this.compose.getSlotLimit(slot + this.minSlot);
        }
        return 0;
    }
    
    private boolean checkSlot(final int localSlot) {
        return localSlot + this.minSlot < this.maxSlot;
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.checkSlot(slot) && this.compose.isItemValid(slot + this.minSlot, stack);
    }
}
