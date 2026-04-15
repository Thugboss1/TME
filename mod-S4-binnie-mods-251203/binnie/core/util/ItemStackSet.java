// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Set;

public class ItemStackSet implements Set<ItemStack>
{
    protected final List<ItemStack> itemStacks;
    
    public ItemStackSet() {
        this.itemStacks = new ArrayList<ItemStack>();
    }
    
    @Override
    public String toString() {
        return this.itemStacks.toString();
    }
    
    protected ItemStack getExisting(final ItemStack stack) {
        for (final ItemStack stack2 : this.itemStacks) {
            if (ItemStack.func_179545_c(stack2, stack) && ItemStack.func_77970_a(stack2, stack)) {
                return stack2;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean add(final ItemStack e) {
        if (!e.func_190926_b()) {
            final ItemStack existing = this.getExisting(e);
            if (existing.func_190926_b()) {
                return this.itemStacks.add(e.func_77946_l());
            }
            existing.func_190917_f(e.func_190916_E());
        }
        return false;
    }
    
    @Override
    public boolean addAll(final Collection<? extends ItemStack> c) {
        boolean addedAll = true;
        for (final ItemStack stack : c) {
            addedAll = (this.add(stack) && addedAll);
        }
        return addedAll;
    }
    
    @Override
    public void clear() {
        this.itemStacks.clear();
    }
    
    @Override
    public boolean contains(final Object o) {
        return o instanceof ItemStack && !this.getExisting((ItemStack)o).func_190926_b();
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        boolean addedAll = true;
        for (final Object o : c) {
            addedAll = (addedAll && this.contains(o));
        }
        return false;
    }
    
    @Override
    public boolean isEmpty() {
        return this.itemStacks.isEmpty();
    }
    
    @Override
    public Iterator<ItemStack> iterator() {
        return this.itemStacks.iterator();
    }
    
    @Override
    public boolean remove(final Object o) {
        if (this.contains(o)) {
            final ItemStack r = (ItemStack)o;
            final ItemStack existing = this.getExisting(r);
            if (!existing.func_190926_b() && existing.func_190916_E() > r.func_190916_E()) {
                existing.func_190918_g(r.func_190916_E());
            }
            else {
                this.itemStacks.remove(existing);
            }
        }
        return false;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        boolean addedAll = true;
        for (final Object o : c) {
            final boolean removed = this.remove(o);
            addedAll = (removed && addedAll);
        }
        return false;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.itemStacks.retainAll(c);
    }
    
    @Override
    public int size() {
        return this.itemStacks.size();
    }
    
    @Override
    public Object[] toArray() {
        return this.itemStacks.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.itemStacks.toArray(a);
    }
}
