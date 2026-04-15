// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.helpers.ItemHandlerUtil;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public class WrapperChainedItemHandler implements IItemHandlerModifiable
{
    private IItemHandler[] itemHandler;
    private int[] baseIndex;
    private int slotCount;
    
    public WrapperChainedItemHandler(final IItemHandler... itemHandler) {
        this.setItemHandlers(itemHandler);
    }
    
    private void setItemHandlers(final IItemHandler[] handlers) {
        this.itemHandler = handlers;
        this.baseIndex = new int[this.itemHandler.length];
        int index = 0;
        for (int i = 0; i < this.itemHandler.length; ++i) {
            index += this.itemHandler[i].getSlots();
            this.baseIndex[i] = index;
        }
        this.slotCount = index;
    }
    
    private int getIndexForSlot(final int slot) {
        if (slot < 0) {
            return -1;
        }
        for (int i = 0; i < this.baseIndex.length; ++i) {
            if (slot - this.baseIndex[i] < 0) {
                return i;
            }
        }
        return -1;
    }
    
    private IItemHandler getHandlerFromIndex(final int index) {
        if (index < 0 || index >= this.itemHandler.length) {
            return EmptyHandler.INSTANCE;
        }
        return this.itemHandler[index];
    }
    
    private int getSlotFromIndex(final int slot, final int index) {
        if (index <= 0 || index >= this.baseIndex.length) {
            return slot;
        }
        return slot - this.baseIndex[index - 1];
    }
    
    public void cycleOrder() {
        if (this.itemHandler.length > 1) {
            final ArrayList<IItemHandler> newOrder = new ArrayList<IItemHandler>();
            newOrder.add(this.itemHandler[this.itemHandler.length - 1]);
            for (int i = 0; i < this.itemHandler.length - 1; ++i) {
                newOrder.add(this.itemHandler[i]);
            }
            this.setItemHandlers(newOrder.toArray(new IItemHandler[this.itemHandler.length]));
        }
    }
    
    public int getSlots() {
        return this.slotCount;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        final int index = this.getIndexForSlot(slot);
        final IItemHandler handler = this.getHandlerFromIndex(index);
        final int targetSlot = this.getSlotFromIndex(slot, index);
        return handler.getStackInSlot(targetSlot);
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        final int index = this.getIndexForSlot(slot);
        final IItemHandler handler = this.getHandlerFromIndex(index);
        final int targetSlot = this.getSlotFromIndex(slot, index);
        return handler.insertItem(targetSlot, stack, simulate);
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        final int index = this.getIndexForSlot(slot);
        final IItemHandler handler = this.getHandlerFromIndex(index);
        final int targetSlot = this.getSlotFromIndex(slot, index);
        return handler.extractItem(targetSlot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        final int index = this.getIndexForSlot(slot);
        final IItemHandler handler = this.getHandlerFromIndex(index);
        final int localSlot = this.getSlotFromIndex(slot, index);
        return handler.getSlotLimit(localSlot);
    }
    
    public void setStackInSlot(final int slot, final ItemStack stack) {
        final int index = this.getIndexForSlot(slot);
        final IItemHandler handler = this.getHandlerFromIndex(index);
        final int targetSlot = this.getSlotFromIndex(slot, index);
        ItemHandlerUtil.setStackInSlot(handler, targetSlot, stack);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        final int index = this.getIndexForSlot(slot);
        final IItemHandler handler = this.getHandlerFromIndex(index);
        final int targetSlot = this.getSlotFromIndex(slot, index);
        return handler.isItemValid(targetSlot, stack);
    }
}
