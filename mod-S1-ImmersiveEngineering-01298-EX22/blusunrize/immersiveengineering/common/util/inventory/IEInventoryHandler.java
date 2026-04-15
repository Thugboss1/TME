// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.inventory;

import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class IEInventoryHandler implements IItemHandlerModifiable
{
    int slots;
    IIEInventory inv;
    int slotOffset;
    boolean[] canInsert;
    boolean[] canExtract;
    
    public IEInventoryHandler(final int slots, final IIEInventory inventory, final int slotOffset, final boolean[] canInsert, final boolean[] canExtract) {
        this.slots = slots;
        this.inv = inventory;
        this.slotOffset = slotOffset;
        this.canInsert = canInsert;
        this.canExtract = canExtract;
    }
    
    public IEInventoryHandler(final int slots, final IIEInventory inventory) {
        this(slots, inventory, 0, new boolean[slots], new boolean[slots]);
        for (int i = 0; i < slots; ++i) {
            this.canExtract[i] = (this.canInsert[i] = true);
        }
    }
    
    public IEInventoryHandler(final int slots, final IIEInventory inventory, final int slotOffset, final boolean canInsert, final boolean canExtract) {
        this(slots, inventory, slotOffset, new boolean[slots], new boolean[slots]);
        for (int i = 0; i < slots; ++i) {
            this.canInsert[i] = canInsert;
            this.canExtract[i] = canExtract;
        }
    }
    
    public int getSlots() {
        return this.slots;
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return (ItemStack)this.inv.getInventory().get(this.slotOffset + slot);
    }
    
    public ItemStack insertItem(final int slot, ItemStack stack, final boolean simulate) {
        if (!this.canInsert[slot] || stack.func_190926_b()) {
            return stack;
        }
        stack = stack.func_77946_l();
        if (!this.inv.isStackValid(this.slotOffset + slot, stack)) {
            return stack;
        }
        final int offsetSlot = this.slotOffset + slot;
        final ItemStack currentStack = (ItemStack)this.inv.getInventory().get(offsetSlot);
        if (currentStack.func_190926_b()) {
            final int accepted = Math.min(stack.func_77976_d(), this.inv.getSlotLimit(offsetSlot));
            if (accepted >= stack.func_190916_E()) {
                if (!simulate) {
                    this.inv.getInventory().set(offsetSlot, (Object)stack);
                    this.inv.doGraphicalUpdates(offsetSlot);
                }
                return ItemStack.field_190927_a;
            }
            if (!simulate) {
                this.inv.getInventory().set(offsetSlot, (Object)stack.func_77979_a(accepted));
                this.inv.doGraphicalUpdates(offsetSlot);
                return stack;
            }
            stack.func_190918_g(accepted);
            return stack;
        }
        else {
            if (!ItemHandlerHelper.canItemStacksStack(stack, currentStack)) {
                return stack;
            }
            final int accepted = Math.min(stack.func_77976_d(), this.inv.getSlotLimit(offsetSlot)) - currentStack.func_190916_E();
            if (accepted >= stack.func_190916_E()) {
                if (!simulate) {
                    final ItemStack newStack = stack.func_77946_l();
                    newStack.func_190917_f(currentStack.func_190916_E());
                    this.inv.getInventory().set(offsetSlot, (Object)newStack);
                    this.inv.doGraphicalUpdates(offsetSlot);
                }
                return ItemStack.field_190927_a;
            }
            if (!simulate) {
                final ItemStack newStack = stack.func_77979_a(accepted);
                newStack.func_190917_f(currentStack.func_190916_E());
                this.inv.getInventory().set(offsetSlot, (Object)newStack);
                this.inv.doGraphicalUpdates(offsetSlot);
                return stack;
            }
            stack.func_190918_g(accepted);
            return stack;
        }
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (!this.canExtract[slot] || amount == 0) {
            return ItemStack.field_190927_a;
        }
        final int offsetSlot = this.slotOffset + slot;
        ItemStack currentStack = (ItemStack)this.inv.getInventory().get(offsetSlot);
        if (currentStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int extracted = Math.min(currentStack.func_190916_E(), amount);
        final ItemStack copy = currentStack.func_77946_l();
        copy.func_190920_e(extracted);
        if (!simulate) {
            if (extracted < currentStack.func_190916_E()) {
                currentStack.func_190918_g(extracted);
            }
            else {
                currentStack = ItemStack.field_190927_a;
            }
            this.inv.getInventory().set(offsetSlot, (Object)currentStack);
            this.inv.doGraphicalUpdates(offsetSlot);
        }
        return copy;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.inv.getInventory().set(this.slotOffset + slot, (Object)stack);
        this.inv.doGraphicalUpdates(this.slotOffset + slot);
    }
}
