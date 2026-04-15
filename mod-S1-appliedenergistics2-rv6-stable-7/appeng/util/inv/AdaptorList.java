// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.iterators.StackToSlotIterator;
import appeng.api.config.FuzzyMode;
import java.util.Iterator;
import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import java.util.List;
import appeng.util.InventoryAdaptor;

public class AdaptorList extends InventoryAdaptor
{
    private final List<ItemStack> i;
    
    public AdaptorList(final List<ItemStack> s) {
        this.i = s;
    }
    
    @Override
    public boolean hasSlots() {
        return !this.i.isEmpty();
    }
    
    @Override
    public ItemStack removeItems(int amount, final ItemStack filter, final IInventoryDestination destination) {
        for (int s = this.i.size(), x = 0; x < s; ++x) {
            final ItemStack is = this.i.get(x);
            if (!is.func_190926_b() && (filter.func_190926_b() || Platform.itemComparisons().isSameItem(is, filter))) {
                if (amount > is.func_190916_E()) {
                    amount = is.func_190916_E();
                }
                if (destination != null && !destination.canInsert(is)) {
                    amount = 0;
                }
                if (amount > 0) {
                    final ItemStack rv = is.func_77946_l();
                    rv.func_190920_e(amount);
                    is.func_190917_f(-amount);
                    if (is.func_190916_E() <= 0) {
                        this.i.remove(x);
                    }
                    return rv;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack simulateRemove(int amount, final ItemStack filter, final IInventoryDestination destination) {
        for (final ItemStack is : this.i) {
            if (!is.func_190926_b() && (filter.func_190926_b() || Platform.itemComparisons().isSameItem(is, filter))) {
                if (amount > is.func_190916_E()) {
                    amount = is.func_190916_E();
                }
                if (destination != null && !destination.canInsert(is)) {
                    amount = 0;
                }
                if (amount > 0) {
                    final ItemStack rv = is.func_77946_l();
                    rv.func_190920_e(amount);
                    return rv;
                }
                continue;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack removeSimilarItems(int amount, final ItemStack filter, final FuzzyMode fuzzyMode, final IInventoryDestination destination) {
        for (int s = this.i.size(), x = 0; x < s; ++x) {
            final ItemStack is = this.i.get(x);
            if (!is.func_190926_b() && (filter.func_190926_b() || Platform.itemComparisons().isFuzzyEqualItem(is, filter, fuzzyMode))) {
                if (amount > is.func_190916_E()) {
                    amount = is.func_190916_E();
                }
                if (destination != null && !destination.canInsert(is)) {
                    amount = 0;
                }
                if (amount > 0) {
                    final ItemStack rv = is.func_77946_l();
                    rv.func_190920_e(amount);
                    is.func_190917_f(-amount);
                    if (is.func_190916_E() <= 0) {
                        this.i.remove(x);
                    }
                    return rv;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack simulateSimilarRemove(int amount, final ItemStack filter, final FuzzyMode fuzzyMode, final IInventoryDestination destination) {
        for (final ItemStack is : this.i) {
            if (!is.func_190926_b() && (filter.func_190926_b() || Platform.itemComparisons().isFuzzyEqualItem(is, filter, fuzzyMode))) {
                if (amount > is.func_190916_E()) {
                    amount = is.func_190916_E();
                }
                if (destination != null && !destination.canInsert(is)) {
                    amount = 0;
                }
                if (amount > 0) {
                    final ItemStack rv = is.func_77946_l();
                    rv.func_190920_e(amount);
                    return rv;
                }
                continue;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack addItems(final ItemStack toBeAdded) {
        if (toBeAdded.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (toBeAdded.func_190916_E() == 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack left = toBeAdded.func_77946_l();
        for (final ItemStack is : this.i) {
            if (ItemStack.func_179545_c(is, left)) {
                is.func_190917_f(left.func_190916_E());
                return ItemStack.field_190927_a;
            }
        }
        this.i.add(left);
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack simulateAdd(final ItemStack toBeSimulated) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean containsItems() {
        for (final ItemStack is : this.i) {
            if (!is.func_190926_b()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Iterator<ItemSlot> iterator() {
        return new StackToSlotIterator(this.i.iterator());
    }
}
