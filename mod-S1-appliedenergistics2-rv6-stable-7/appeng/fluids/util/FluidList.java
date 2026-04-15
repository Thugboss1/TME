// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.util;

import appeng.api.storage.data.IAEStack;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import appeng.api.config.FuzzyMode;
import java.util.HashMap;
import java.util.Map;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.data.IItemList;

public final class FluidList implements IItemList<IAEFluidStack>
{
    private final Map<IAEFluidStack, IAEFluidStack> records;
    
    public FluidList() {
        this.records = new HashMap<IAEFluidStack, IAEFluidStack>();
    }
    
    @Override
    public void add(final IAEFluidStack option) {
        if (option == null) {
            return;
        }
        final IAEFluidStack st = this.getFluidRecord(option);
        if (st != null) {
            st.add(option);
            return;
        }
        final IAEFluidStack opt = option.copy();
        this.putFluidRecord(opt);
    }
    
    @Override
    public IAEFluidStack findPrecise(final IAEFluidStack fluidStack) {
        if (fluidStack == null) {
            return null;
        }
        return this.getFluidRecord(fluidStack);
    }
    
    @Override
    public Collection<IAEFluidStack> findFuzzy(final IAEFluidStack filter, final FuzzyMode fuzzy) {
        if (filter == null) {
            return (Collection<IAEFluidStack>)Collections.emptyList();
        }
        return Collections.singletonList(this.findPrecise(filter));
    }
    
    @Override
    public boolean isEmpty() {
        return !this.iterator().hasNext();
    }
    
    @Override
    public void addStorage(final IAEFluidStack option) {
        if (option == null) {
            return;
        }
        final IAEFluidStack st = this.getFluidRecord(option);
        if (st != null) {
            st.incStackSize(option.getStackSize());
            return;
        }
        final IAEFluidStack opt = option.copy();
        this.putFluidRecord(opt);
    }
    
    @Override
    public void addCrafting(final IAEFluidStack option) {
        if (option == null) {
            return;
        }
        final IAEFluidStack st = this.getFluidRecord(option);
        if (st != null) {
            st.setCraftable(true);
            return;
        }
        final IAEFluidStack opt = option.copy();
        opt.setStackSize(0L);
        opt.setCraftable(true);
        this.putFluidRecord(opt);
    }
    
    @Override
    public void addRequestable(final IAEFluidStack option) {
        if (option == null) {
            return;
        }
        final IAEFluidStack st = this.getFluidRecord(option);
        if (st != null) {
            st.setCountRequestable(st.getCountRequestable() + option.getCountRequestable());
            return;
        }
        final IAEFluidStack opt = option.copy();
        opt.setStackSize(0L);
        opt.setCraftable(false);
        opt.setCountRequestable(option.getCountRequestable());
        this.putFluidRecord(opt);
    }
    
    @Override
    public IAEFluidStack getFirstItem() {
        final Iterator<IAEFluidStack> iterator = this.iterator();
        if (iterator.hasNext()) {
            final IAEFluidStack stackType = iterator.next();
            return stackType;
        }
        return null;
    }
    
    @Override
    public int size() {
        return this.records.values().size();
    }
    
    @Override
    public Iterator<IAEFluidStack> iterator() {
        return new MeaningfulFluidIterator<IAEFluidStack>(this.records.values().iterator());
    }
    
    @Override
    public void resetStatus() {
        for (final IAEFluidStack i : this) {
            i.reset();
        }
    }
    
    private IAEFluidStack getFluidRecord(final IAEFluidStack fluid) {
        return this.records.get(fluid);
    }
    
    private IAEFluidStack putFluidRecord(final IAEFluidStack fluid) {
        return this.records.put(fluid, fluid);
    }
}
