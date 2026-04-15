// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.items.IItemHandler;

public class SimulatedInv implements IItemHandler
{
    public static final int REBUILD_THRESHOLD = 128;
    public static SimulatedInv INSTANCE;
    IItemHandler originalLogic;
    IItemHandler slotHandler;
    NonNullList<ItemStack> items;
    int size;
    
    public static SimulatedInv wrapHandler(final IItemHandler handler) {
        return SimulatedInv.INSTANCE.setTarget(handler);
    }
    
    public SimulatedInv setTarget(final IItemHandler target) {
        this.originalLogic = target;
        this.size = target.getSlots();
        if (this.items == null || this.items.size() < this.size || (this.size < 128 && this.items.size() >= 128)) {
            this.items = (NonNullList<ItemStack>)NonNullList.func_191197_a(target.getSlots(), (Object)ItemStack.field_190927_a);
            this.slotHandler = (IItemHandler)new ItemStackHandler((NonNullList)this.items);
        }
        for (int i = 0; i < this.size; ++i) {
            final ItemStack stackInSlot = target.getStackInSlot(i);
            this.items.set(i, (Object)(stackInSlot.func_190926_b() ? ItemStack.field_190927_a : stackInSlot.func_77946_l()));
        }
        return this;
    }
    
    public int getSlots() {
        return this.size;
    }
    
    public ItemStack getStackInSlot(final int i) {
        return (ItemStack)this.items.get(i);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b() || stack.func_190916_E() == 0) {
            return ItemStack.field_190927_a;
        }
        if (this.originalLogic == null) {
            return stack;
        }
        final int originalStackSize = stack.func_190916_E();
        final ItemStack copy = stack.func_77946_l();
        final int maxStackSize = copy.func_77976_d();
        copy.func_190920_e(maxStackSize);
        final ItemStack insertItem = this.originalLogic.insertItem(slot, copy, true);
        if (insertItem == copy) {
            return stack;
        }
        final int insertable = Math.min(this.originalLogic.getSlotLimit(slot) - this.slotHandler.getStackInSlot(slot).func_190916_E(), maxStackSize - (insertItem.func_190926_b() ? 0 : insertItem.func_190916_E()));
        if (insertable == 0) {
            return stack;
        }
        if (insertable >= originalStackSize) {
            return this.slotHandler.insertItem(slot, stack, simulate);
        }
        copy.func_190920_e(insertable);
        final int remainderStackSize = originalStackSize - insertable;
        final ItemStack simInsertStack = this.slotHandler.insertItem(slot, copy, simulate);
        if (simInsertStack.func_190926_b() || simInsertStack.func_190916_E() == 0) {
            copy.func_190920_e(remainderStackSize);
        }
        else {
            copy.func_190920_e(remainderStackSize + simInsertStack.func_190916_E());
        }
        return copy;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        throw new UnsupportedOperationException();
    }
    
    public int getSlotLimit(final int slot) {
        return this.originalLogic.getSlotLimit(slot);
    }
    
    static {
        SimulatedInv.INSTANCE = new SimulatedInv();
    }
}
