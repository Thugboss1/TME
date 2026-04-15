// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class InventoryIIH implements IItemHandlerModifiable
{
    private final IItemHandlerModifiable iih;
    final ItemStack stack;
    
    public InventoryIIH(final ItemStack stack) {
        this.stack = stack;
        this.iih = (IItemHandlerModifiable)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.iih.setStackInSlot(slot, stack);
    }
    
    public int getSlots() {
        return this.iih.getSlots();
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return this.iih.getStackInSlot(slot);
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        return this.iih.insertItem(slot, stack, simulate);
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.iih.extractItem(slot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        return this.iih.getSlotLimit(slot);
    }
}
