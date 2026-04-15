// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.bag;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class InventoryFlowerBag implements IItemHandlerModifiable
{
    private final IItemHandlerModifiable bagInv;
    final ItemStack bag;
    
    public InventoryFlowerBag(final ItemStack bag) {
        this.bag = bag;
        this.bagInv = (IItemHandlerModifiable)bag.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.bagInv.setStackInSlot(slot, stack);
    }
    
    public int getSlots() {
        return this.bagInv.getSlots();
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return this.bagInv.getStackInSlot(slot);
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        return this.bagInv.insertItem(slot, stack, simulate);
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.bagInv.extractItem(slot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        return this.bagInv.getSlotLimit(slot);
    }
}
