// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import appeng.api.storage.data.IAEStack;
import com.google.common.collect.Multimap;

public class GenericInterestManager<T>
{
    private final Multimap<IAEStack, T> container;
    private List<SavedTransactions> transactions;
    private int transDepth;
    
    public GenericInterestManager(final Multimap<IAEStack, T> interests) {
        this.transactions = null;
        this.transDepth = 0;
        this.container = interests;
    }
    
    public void enableTransactions() {
        if (this.transDepth == 0) {
            this.transactions = new ArrayList<SavedTransactions>();
        }
        ++this.transDepth;
    }
    
    public void disableTransactions() {
        --this.transDepth;
        if (this.transDepth == 0) {
            final List<SavedTransactions> myActions = this.transactions;
            this.transactions = null;
            for (final SavedTransactions t : myActions) {
                if (t.put) {
                    this.put(t.stack, t.iw);
                }
                else {
                    this.remove(t.stack, t.iw);
                }
            }
        }
    }
    
    public boolean put(final IAEStack stack, final T iw) {
        if (this.transactions != null) {
            this.transactions.add(new SavedTransactions(true, stack, iw));
            return true;
        }
        return this.container.put((Object)stack, (Object)iw);
    }
    
    public boolean remove(final IAEStack stack, final T iw) {
        if (this.transactions != null) {
            this.transactions.add(new SavedTransactions(false, stack, iw));
            return true;
        }
        return this.container.remove((Object)stack, (Object)iw);
    }
    
    public boolean containsKey(final IAEStack stack) {
        return this.container.containsKey((Object)stack);
    }
    
    public Collection<T> get(final IAEStack stack) {
        return this.container.get((Object)stack);
    }
    
    private class SavedTransactions
    {
        private final boolean put;
        private final IAEStack stack;
        private final T iw;
        
        public SavedTransactions(final boolean putOperation, final IAEStack myStack, final T watcher) {
            this.put = putOperation;
            this.stack = myStack;
            this.iw = watcher;
        }
    }
}
