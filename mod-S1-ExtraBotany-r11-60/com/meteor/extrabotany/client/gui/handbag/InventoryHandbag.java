// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.gui.handbag;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class InventoryHandbag implements IItemHandlerModifiable
{
    private final IItemHandlerModifiable boxInv;
    final ItemStack box;
    
    public InventoryHandbag(final ItemStack box) {
        this.box = box;
        this.boxInv = (IItemHandlerModifiable)box.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.boxInv.setStackInSlot(slot, stack);
    }
    
    public int getSlots() {
        return this.boxInv.getSlots();
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return this.boxInv.getStackInSlot(slot);
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        return this.boxInv.insertItem(slot, stack, simulate);
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.boxInv.extractItem(slot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        return this.boxInv.getSlotLimit(slot);
    }
}
