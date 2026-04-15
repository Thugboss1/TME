// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import java.util.Iterator;
import java.util.Collection;
import appeng.api.config.FuzzyMode;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEStack;

public class ItemListIgnoreCrafting<T extends IAEStack<T>> implements IItemList<T>
{
    private final IItemList<T> target;
    
    public ItemListIgnoreCrafting(final IItemList<T> cla) {
        this.target = cla;
    }
    
    @Override
    public void add(T option) {
        if (option != null && option.isCraftable()) {
            option = option.copy();
            option.setCraftable(false);
        }
        this.target.add(option);
    }
    
    @Override
    public T findPrecise(final T i) {
        return this.target.findPrecise(i);
    }
    
    @Override
    public Collection<T> findFuzzy(final T input, final FuzzyMode fuzzy) {
        return this.target.findFuzzy(input, fuzzy);
    }
    
    @Override
    public boolean isEmpty() {
        return this.target.isEmpty();
    }
    
    @Override
    public void addStorage(final T option) {
        this.target.addStorage(option);
    }
    
    @Override
    public void addCrafting(final T option) {
    }
    
    @Override
    public void addRequestable(final T option) {
        this.target.addRequestable(option);
    }
    
    @Override
    public T getFirstItem() {
        return this.target.getFirstItem();
    }
    
    @Override
    public int size() {
        return this.target.size();
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.target.iterator();
    }
    
    @Override
    public void resetStatus() {
        this.target.resetStatus();
    }
}
