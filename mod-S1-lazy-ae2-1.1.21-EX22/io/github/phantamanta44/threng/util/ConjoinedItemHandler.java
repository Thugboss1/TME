// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import net.minecraft.item.ItemStack;
import java.util.Arrays;
import net.minecraftforge.items.IItemHandler;
import java.util.List;
import net.minecraftforge.items.IItemHandlerModifiable;

public class ConjoinedItemHandler implements IItemHandlerModifiable
{
    private final List<IItemHandler> delegates;
    private final int[] thresholds;
    
    public ConjoinedItemHandler(final List<IItemHandler> delegates) {
        this.delegates = delegates;
        this.thresholds = new int[delegates.size()];
        if (!delegates.isEmpty()) {
            this.thresholds[0] = delegates.get(0).getSlots();
            for (int i = 1; i < this.thresholds.length; ++i) {
                this.thresholds[i] = this.thresholds[i - 1] + delegates.get(i).getSlots();
            }
        }
    }
    
    public ConjoinedItemHandler(final IItemHandler... delegates) {
        this(Arrays.asList(delegates));
    }
    
    public int getSlots() {
        return this.delegates.stream().mapToInt(IItemHandler::getSlots).sum();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        final int ihIndex = this.getItemHandler(slot);
        return this.delegates.get(ihIndex).getStackInSlot(slot - this.getBaseSlot(ihIndex));
    }
    
    public void setStackInSlot(final int slot, final ItemStack stack) {
        final int ihIndex = this.getItemHandler(slot);
        final IItemHandler inv = this.delegates.get(ihIndex);
        if (inv instanceof IItemHandlerModifiable) {
            ((IItemHandlerModifiable)inv).setStackInSlot(slot - this.getBaseSlot(ihIndex), stack);
        }
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        final int ihIndex = this.getItemHandler(slot);
        return this.delegates.get(ihIndex).insertItem(slot - this.getBaseSlot(ihIndex), stack, simulate);
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        final int ihIndex = this.getItemHandler(slot);
        return this.delegates.get(ihIndex).extractItem(slot - this.getBaseSlot(ihIndex), amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        final int ihIndex = this.getItemHandler(slot);
        return this.delegates.get(ihIndex).getSlotLimit(slot - this.getBaseSlot(ihIndex));
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        final int ihIndex = this.getItemHandler(slot);
        return this.delegates.get(ihIndex).isItemValid(slot - this.getBaseSlot(ihIndex), stack);
    }
    
    private int getItemHandler(final int index) {
        for (int i = 0; i < this.thresholds.length; ++i) {
            if (index < this.thresholds[i]) {
                return i;
            }
        }
        final int slotCount = this.getSlots();
        if (slotCount == 0) {
            throw new IndexOutOfBoundsException(String.format("%d is not a slot in an empty inventory!", index));
        }
        throw new IndexOutOfBoundsException(String.format("%d is not in slot indices [0, %d)!", index, slotCount));
    }
    
    private int getBaseSlot(final int ihIndex) {
        return (ihIndex == 0) ? 0 : this.thresholds[ihIndex - 1];
    }
}
