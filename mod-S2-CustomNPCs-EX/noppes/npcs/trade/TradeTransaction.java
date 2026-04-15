// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.trade;

import noppes.npcs.util.item.matcher.ItemMatcher;
import noppes.npcs.util.item.ItemUtil;
import noppes.npcs.util.item.ItemMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class TradeTransaction
{
    private final IInventory inventory;
    private final Slot[] slots;
    private final Result result;
    
    public static Builder builder(final EntityPlayer entity) {
        return new Builder((IInventory)entity.field_71071_by);
    }
    
    public static Builder builder(final IInventory inventory) {
        return new Builder(inventory);
    }
    
    private TradeTransaction(final IInventory inventory, final Slot[] slots, final Result result) {
        this.inventory = inventory;
        this.slots = slots;
        this.result = result;
    }
    
    public IInventory getInventory() {
        return this.inventory;
    }
    
    public Result getResult() {
        return this.result;
    }
    
    public void confirm() {
        if (this.slots != null) {
            for (int i = 0; i < this.slots.length; ++i) {
                final Slot slot = this.slots[i];
                if (slot != null) {
                    this.inventory.func_70299_a(i, slot.getStack());
                }
            }
        }
    }
    
    public enum Result
    {
        SUCCESS, 
        FAILURE;
    }
    
    public static class Builder
    {
        private final IInventory inventory;
        private Slot[] slots;
        private Result result;
        
        private Builder(final IInventory inventory) {
            this.slots = null;
            this.result = Result.SUCCESS;
            this.inventory = inventory;
        }
        
        public Result getResult() {
            return this.result;
        }
        
        private void setStackInSlotFrom(final int slot, final ItemStack stack, final int size) {
            final ItemStack newStack = stack.func_77946_l();
            newStack.func_190920_e(size);
            this.setStackInSlot(slot, newStack);
        }
        
        private void setStackInSlot(final int slot, final ItemStack stack) {
            if (this.slots == null) {
                this.slots = new Slot[this.inventory.func_70302_i_()];
            }
            this.slots[slot] = new Slot(stack);
        }
        
        private ItemStack getStackInSlot(final int index) {
            if (this.slots != null) {
                final Slot slot = this.slots[index];
                if (slot != null) {
                    return slot.getStack();
                }
            }
            return this.inventory.func_70301_a(index);
        }
        
        public Builder deposit(final ItemMaterial material) {
            return this.deposit(material.getIcon().func_77946_l());
        }
        
        public Builder deposit(final ItemStack stack) {
            return this.deposit(stack, 0, 36);
        }
        
        public Builder deposit(final ItemStack stack, final int offset, final int length) {
            final int maxStackSize = Math.min(stack.func_77976_d(), this.inventory.func_70297_j_());
            if (maxStackSize > 1) {
                for (int i = offset; i < offset + length && stack.func_190916_E() > 0; ++i) {
                    final ItemStack slotStack = this.getStackInSlot(i);
                    if (!slotStack.func_190926_b() && ItemUtil.canMerge(slotStack, stack)) {
                        final int count = Math.min(stack.func_190916_E(), maxStackSize - slotStack.func_190916_E());
                        if (count > 0) {
                            this.setStackInSlotFrom(i, slotStack, slotStack.func_190916_E() + count);
                            stack.func_190920_e(stack.func_190916_E() - count);
                        }
                    }
                }
            }
            if (stack.func_190916_E() > 0) {
                for (int i = offset; i < offset + length && stack.func_190916_E() > 0; ++i) {
                    final ItemStack slotStack = this.getStackInSlot(i);
                    if (slotStack.func_190926_b()) {
                        final int count = Math.min(stack.func_190916_E(), maxStackSize);
                        if (count > 0) {
                            this.setStackInSlotFrom(i, stack, count);
                            stack.func_190920_e(stack.func_190916_E() - count);
                        }
                    }
                }
            }
            if (stack.func_190916_E() > 0) {
                this.result = Result.FAILURE;
            }
            return this;
        }
        
        public Builder withdraw(final ItemMaterial material) {
            return this.withdraw(material.getIcon().func_77946_l());
        }
        
        public Builder withdraw(final ItemStack stack) {
            return this.withdraw(stack, 0, 36);
        }
        
        public Builder withdraw(final ItemStack stack, final int offset, final int length) {
            return this.withdraw(stack, offset, length, ItemUtil.DEFAULT_MATCHER);
        }
        
        public Builder withdraw(final ItemStack stack, final int offset, final int length, final ItemMatcher matcher) {
            for (int i = offset; i < offset + length && stack.func_190916_E() > 0; ++i) {
                final ItemStack slotStack = this.getStackInSlot(i);
                if (!slotStack.func_190926_b() && ItemUtil.isEquals(slotStack, stack, matcher)) {
                    final int count = Math.min(stack.func_190916_E(), slotStack.func_190916_E());
                    if (count == slotStack.func_190916_E()) {
                        this.setStackInSlot(i, ItemStack.field_190927_a);
                    }
                    else {
                        this.setStackInSlotFrom(i, slotStack, slotStack.func_190916_E() - count);
                    }
                    stack.func_190920_e(stack.func_190916_E() - count);
                }
            }
            if (stack.func_190916_E() > 0) {
                this.result = Result.FAILURE;
            }
            return this;
        }
        
        public int countOf(final ItemStack stack) {
            return this.countOf(stack, 0, this.inventory.func_70302_i_());
        }
        
        public int countOf(final ItemStack stack, final int offset, final int length) {
            return this.countOf(stack, offset, length, ItemUtil.DEFAULT_MATCHER);
        }
        
        public int countOf(final ItemStack stack, final int offset, final int length, final ItemMatcher matcher) {
            int count = 0;
            for (int i = offset; i < offset + length; ++i) {
                final ItemStack slotStack = this.getStackInSlot(i);
                if (!slotStack.func_190926_b() && ItemUtil.isEquals(slotStack, stack, matcher)) {
                    count += slotStack.func_190916_E();
                }
            }
            return count / stack.func_190916_E();
        }
        
        public TradeTransaction build() {
            return new TradeTransaction(this.inventory, this.slots, this.result, null);
        }
    }
    
    private static class Slot
    {
        private final ItemStack stack;
        
        public Slot(final ItemStack stack) {
            this.stack = stack;
        }
        
        public ItemStack getStack() {
            return this.stack;
        }
    }
}
