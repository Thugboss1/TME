// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraftforge.items.IItemHandler;

public class ItemHandlerInventoryManipulator implements Iterable<IInvSlot>
{
    private final IItemHandler inv;
    
    public ItemHandlerInventoryManipulator(final IItemHandler inv) {
        this.inv = inv;
    }
    
    @Override
    public Iterator<IInvSlot> iterator() {
        return new InvIterator(this.inv);
    }
    
    @Nullable
    public ItemStack tryAddStack(final ItemStack stack) {
        return this.addStack(stack, false);
    }
    
    @Nullable
    public ItemStack addStack(final ItemStack stack) {
        return this.addStack(stack, true);
    }
    
    public ItemStack removeItem(final Predicate<ItemStack> filter) {
        for (final IInvSlot slot : this) {
            final ItemStack stack = slot.getStackInSlot();
            if (!stack.func_190926_b() && slot.canTakeStackFromSlot(stack) && filter.test(stack)) {
                return slot.decreaseStackInSlot();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean transferOneStack(final IItemHandler dest, final Predicate<ItemStack> filter) {
        return this.transferStacks(dest, filter, true);
    }
    
    public boolean transferStacks(final IItemHandler dest, final Predicate<ItemStack> filter) {
        return this.transferStacks(dest, filter, false);
    }
    
    private boolean transferStacks(final IItemHandler dest, final Predicate<ItemStack> filter, final boolean singleStack) {
        final ItemHandlerInventoryManipulator destManipulator = new ItemHandlerInventoryManipulator(dest);
        boolean stacksMoved = false;
        for (int slotIndex = 0; slotIndex < this.inv.getSlots(); ++slotIndex) {
            final ItemStack targetStack = this.inv.extractItem(slotIndex, Integer.MAX_VALUE, true);
            if (!targetStack.func_190926_b() && filter.test(targetStack)) {
                int extractStackSize = targetStack.func_190916_E();
                final ItemStack remaining = destManipulator.tryAddStack(targetStack);
                if (remaining != null) {
                    extractStackSize -= remaining.func_190916_E();
                }
                if (extractStackSize > 0) {
                    final ItemStack extracted = this.inv.extractItem(slotIndex, extractStackSize, false);
                    destManipulator.addStack(extracted);
                    stacksMoved = true;
                    if (singleStack) {
                        return true;
                    }
                }
            }
        }
        return stacksMoved;
    }
    
    @Nullable
    protected ItemStack addStack(ItemStack stack, final boolean doAdd) {
        if (stack.func_190926_b()) {
            return null;
        }
        stack = stack.func_77946_l();
        final List<IInvSlot> filledSlots = new ArrayList<IInvSlot>(this.inv.getSlots());
        final List<IInvSlot> emptySlots = new ArrayList<IInvSlot>(this.inv.getSlots());
        for (final IInvSlot slot : new ItemHandlerInventoryManipulator(this.inv)) {
            if (slot.canPutStackInSlot(stack)) {
                if (slot.getStackInSlot().func_190926_b()) {
                    emptySlots.add(slot);
                }
                else {
                    filledSlots.add(slot);
                }
            }
        }
        int injected = 0;
        injected = this.tryPut(filledSlots, stack, injected, doAdd);
        injected = this.tryPut(emptySlots, stack, injected, doAdd);
        stack.func_190918_g(injected);
        return stack;
    }
    
    private int tryPut(final List<IInvSlot> slots, final ItemStack stack, int injected, final boolean doAdd) {
        if (injected >= stack.func_190916_E()) {
            return injected;
        }
        for (final IInvSlot slot : slots) {
            final ItemStack stackToInsert = stack.func_77946_l();
            final int stackToInsertSize = stack.func_190916_E() - injected;
            stackToInsert.func_190920_e(stackToInsertSize);
            final ItemStack remainder = this.inv.insertItem(slot.getIndex(), stackToInsert, !doAdd);
            if (remainder.func_190926_b()) {
                return stack.func_190916_E();
            }
            injected += stackToInsertSize - remainder.func_190916_E();
            if (injected >= stack.func_190916_E()) {
                return injected;
            }
        }
        return injected;
    }
}
