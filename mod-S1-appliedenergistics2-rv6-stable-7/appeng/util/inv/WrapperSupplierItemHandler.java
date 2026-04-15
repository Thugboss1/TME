// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import java.util.function.Supplier;
import net.minecraftforge.items.IItemHandlerModifiable;

public class WrapperSupplierItemHandler implements IItemHandlerModifiable
{
    private final Supplier<IItemHandler> sourceHandler;
    
    public WrapperSupplierItemHandler(final Supplier<IItemHandler> source) {
        this.sourceHandler = source;
    }
    
    public int getSlots() {
        return this.sourceHandler.get().getSlots();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return this.sourceHandler.get().getStackInSlot(slot);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        return this.sourceHandler.get().insertItem(slot, stack, simulate);
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.sourceHandler.get().extractItem(slot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        return this.sourceHandler.get().getSlotLimit(slot);
    }
    
    public void setStackInSlot(final int slot, final ItemStack stack) {
        ItemHandlerUtil.setStackInSlot(this.sourceHandler.get(), slot, stack);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.sourceHandler.get().isItemValid(slot, stack);
    }
}
