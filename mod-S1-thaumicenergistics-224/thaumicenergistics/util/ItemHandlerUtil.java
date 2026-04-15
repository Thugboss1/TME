// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class ItemHandlerUtil
{
    @Nonnull
    public static ItemStack insert(final IItemHandler handler, final ItemStack stack) {
        return insert(handler, stack, false);
    }
    
    @Nonnull
    public static ItemStack insertSim(final IItemHandler handler, final ItemStack stack) {
        return insert(handler, stack, true);
    }
    
    @Nonnull
    public static ItemStack extract(final IItemHandler handler, final ItemStack stack) {
        return extract(handler, stack, false);
    }
    
    @Nonnull
    public static ItemStack extractSim(final IItemHandler handler, final ItemStack stack) {
        return extract(handler, stack, true);
    }
    
    @Nonnull
    public static ItemStack insert(final IItemHandler handler, final ItemStack original, final boolean simulate) {
        if (original == null || original.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStack copy = original.func_77946_l();
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            final ItemStack existing = handler.getStackInSlot(slot);
            if (ForgeUtil.areItemStacksEqual(existing, copy)) {
                copy = handler.insertItem(slot, copy, simulate);
            }
            if (copy.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            copy = handler.insertItem(slot, copy, simulate);
            if (copy.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
        }
        return copy;
    }
    
    @Nonnull
    public static ItemStack extract(final IItemHandler handler, final ItemStack original, final boolean simulate) {
        if (original == null || original.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        ItemStack extracted = null;
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            if (extracted != null && original.func_190916_E() == extracted.func_190916_E()) {
                return extracted;
            }
            final ItemStack inSlot = handler.getStackInSlot(slot);
            if (!inSlot.func_190926_b()) {
                if (ForgeUtil.areItemStacksEqual(original, inSlot)) {
                    if (extracted == null) {
                        extracted = handler.extractItem(slot, original.func_190916_E(), simulate);
                    }
                    else {
                        final ItemStack s = handler.extractItem(slot, original.func_190916_E() - extracted.func_190916_E(), simulate);
                        if (!s.func_190926_b()) {
                            if (ForgeUtil.areItemStacksEqual(original, s)) {
                                extracted.func_190917_f(s.func_190916_E());
                            }
                        }
                    }
                }
            }
        }
        return (extracted == null || extracted.func_190926_b()) ? ItemStack.field_190927_a : extracted;
    }
    
    public static void getInventoryAsList(final IItemHandler handler, final List<ItemStack> list) {
        if (handler == null) {
            return;
        }
        for (int i = 0; i < handler.getSlots(); ++i) {
            final ItemStack stack = handler.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                list.add(stack);
            }
        }
    }
}
