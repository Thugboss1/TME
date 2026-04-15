// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import appeng.api.storage.data.IAEStack;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import appeng.api.config.FuzzyMode;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.NavigableMap;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;

public final class ItemList implements IItemList<IAEItemStack>
{
    private final NavigableMap<AESharedItemStack, IAEItemStack> records;
    
    public ItemList() {
        this.records = new ConcurrentSkipListMap<AESharedItemStack, IAEItemStack>();
    }
    
    @Override
    public void add(final IAEItemStack option) {
        if (option == null) {
            return;
        }
        final IAEItemStack st = this.records.get(((AEItemStack)option).getSharedStack());
        if (st != null) {
            st.add(option);
            return;
        }
        final IAEItemStack opt = option.copy();
        this.putItemRecord(opt);
    }
    
    @Override
    public IAEItemStack findPrecise(final IAEItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        return this.records.get(((AEItemStack)itemStack).getSharedStack());
    }
    
    @Override
    public Collection<IAEItemStack> findFuzzy(final IAEItemStack filter, final FuzzyMode fuzzy) {
        if (filter == null) {
            return (Collection<IAEItemStack>)Collections.emptyList();
        }
        final AEItemStack ais = (AEItemStack)filter;
        return ais.getOre().map(or -> {
            if (or.getAEEquivalents().size() == 1) {
                final IAEItemStack is = or.getAEEquivalents().get(0);
                return this.findFuzzyDamage(is, fuzzy, is.getItemDamage() == 32767);
            }
            else {
                final ArrayList<IAEItemStack> output = new ArrayList<IAEItemStack>();
                or.getAEEquivalents().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final IAEItemStack is2 = iterator.next();
                    output.addAll((Collection<?>)this.findFuzzyDamage(is2, fuzzy, is2.getItemDamage() == 32767));
                }
                return output;
            }
        }).orElse(this.findFuzzyDamage(ais, fuzzy, false));
    }
    
    @Override
    public boolean isEmpty() {
        return !this.iterator().hasNext();
    }
    
    @Override
    public void addStorage(final IAEItemStack option) {
        if (option == null) {
            return;
        }
        final IAEItemStack st = this.records.get(((AEItemStack)option).getSharedStack());
        if (st != null) {
            st.incStackSize(option.getStackSize());
            return;
        }
        final IAEItemStack opt = option.copy();
        this.putItemRecord(opt);
    }
    
    @Override
    public void addCrafting(final IAEItemStack option) {
        if (option == null) {
            return;
        }
        final IAEItemStack st = this.records.get(((AEItemStack)option).getSharedStack());
        if (st != null) {
            st.setCraftable(true);
            return;
        }
        final IAEItemStack opt = option.copy();
        opt.setStackSize(0L);
        opt.setCraftable(true);
        this.putItemRecord(opt);
    }
    
    @Override
    public void addRequestable(final IAEItemStack option) {
        if (option == null) {
            return;
        }
        final IAEItemStack st = this.records.get(((AEItemStack)option).getSharedStack());
        if (st != null) {
            st.setCountRequestable(st.getCountRequestable() + option.getCountRequestable());
            return;
        }
        final IAEItemStack opt = option.copy();
        opt.setStackSize(0L);
        opt.setCraftable(false);
        opt.setCountRequestable(option.getCountRequestable());
        this.putItemRecord(opt);
    }
    
    @Override
    public IAEItemStack getFirstItem() {
        final Iterator<IAEItemStack> iterator = this.iterator();
        if (iterator.hasNext()) {
            final IAEItemStack stackType = iterator.next();
            return stackType;
        }
        return null;
    }
    
    @Override
    public int size() {
        return this.records.size();
    }
    
    @Override
    public Iterator<IAEItemStack> iterator() {
        return new MeaningfulItemIterator<IAEItemStack>(this.records.values().iterator());
    }
    
    @Override
    public void resetStatus() {
        for (final IAEItemStack i : this) {
            i.reset();
        }
    }
    
    private IAEItemStack putItemRecord(final IAEItemStack itemStack) {
        return this.records.put(((AEItemStack)itemStack).getSharedStack(), itemStack);
    }
    
    private Collection<IAEItemStack> findFuzzyDamage(final IAEItemStack filter, final FuzzyMode fuzzy, final boolean ignoreMeta) {
        final AEItemStack itemStack = (AEItemStack)filter;
        final AESharedItemStack.Bounds bounds = itemStack.getSharedStack().getBounds(fuzzy, ignoreMeta);
        return this.records.subMap(bounds.lower(), true, bounds.upper(), true).descendingMap().values();
    }
}
