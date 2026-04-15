// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng;

import java.util.Collections;
import java.util.Collection;
import appeng.api.config.FuzzyMode;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.api.util.MeaningfulEssentiaIterator;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.data.IItemList;

public class EssentiaList implements IItemList<IAEEssentiaStack>
{
    private final Map<IAEEssentiaStack, IAEEssentiaStack> records;
    
    public EssentiaList() {
        this.records = new HashMap<IAEEssentiaStack, IAEEssentiaStack>();
    }
    
    public void addStorage(final IAEEssentiaStack option) {
        if (option == null) {
            return;
        }
        final IAEEssentiaStack st = this.getEssentiaRecord(option);
        if (st != null) {
            st.incStackSize(option.getStackSize());
            return;
        }
        final IAEEssentiaStack opt = (IAEEssentiaStack)option.copy();
        this.putEssentiaRecord(opt);
    }
    
    public void addCrafting(final IAEEssentiaStack option) {
        if (option == null) {
            return;
        }
        final IAEEssentiaStack st = this.getEssentiaRecord(option);
        if (st != null) {
            st.setCraftable(true);
            return;
        }
        final IAEEssentiaStack opt = (IAEEssentiaStack)option.copy();
        opt.setStackSize(0L);
        opt.setCraftable(true);
        this.putEssentiaRecord(opt);
    }
    
    public void addRequestable(final IAEEssentiaStack option) {
        if (option == null) {
            return;
        }
        final IAEEssentiaStack st = this.getEssentiaRecord(option);
        if (st != null) {
            st.setCountRequestable(st.getCountRequestable() + option.getCountRequestable());
            return;
        }
        final IAEEssentiaStack opt = (IAEEssentiaStack)option.copy();
        opt.setStackSize(0L);
        opt.setCraftable(false);
        opt.setCountRequestable(option.getCountRequestable());
        this.putEssentiaRecord(opt);
    }
    
    public IAEEssentiaStack getFirstItem() {
        final Iterator<IAEEssentiaStack> iterator = this.iterator();
        if (iterator.hasNext()) {
            final IAEEssentiaStack stack = iterator.next();
            return stack;
        }
        return null;
    }
    
    public int size() {
        return this.records.values().size();
    }
    
    public Iterator<IAEEssentiaStack> iterator() {
        return new MeaningfulEssentiaIterator<IAEEssentiaStack>(this.records.values().iterator());
    }
    
    public void resetStatus() {
        for (final IAEEssentiaStack s : this) {
            s.reset();
        }
    }
    
    public void add(final IAEEssentiaStack option) {
        if (option == null) {
            return;
        }
        final IAEEssentiaStack stack = this.getEssentiaRecord(option);
        if (stack != null) {
            stack.add((IAEStack)option);
            return;
        }
        final IAEEssentiaStack opt = (IAEEssentiaStack)option.copy();
        this.putEssentiaRecord(opt);
    }
    
    public IAEEssentiaStack findPrecise(final IAEEssentiaStack stack) {
        return (stack == null) ? null : this.getEssentiaRecord(stack);
    }
    
    public Collection<IAEEssentiaStack> findFuzzy(final IAEEssentiaStack stack, final FuzzyMode mode) {
        return (stack == null) ? Collections.emptyList() : Collections.singletonList(this.findPrecise(stack));
    }
    
    public boolean isEmpty() {
        return !this.iterator().hasNext();
    }
    
    private IAEEssentiaStack getEssentiaRecord(final IAEEssentiaStack stack) {
        return this.records.get(stack);
    }
    
    private IAEEssentiaStack putEssentiaRecord(final IAEEssentiaStack stack) {
        return this.records.put(stack, stack);
    }
}
