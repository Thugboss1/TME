// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import java.util.Iterator;
import java.util.HashSet;
import appeng.api.storage.data.IAEStack;
import java.util.Set;
import appeng.api.networking.storage.IStackWatcherHost;
import appeng.me.cache.GridStorageCache;
import appeng.api.networking.storage.IStackWatcher;

public class ItemWatcher implements IStackWatcher
{
    private final GridStorageCache gsc;
    private final IStackWatcherHost myObject;
    private final Set<IAEStack> myInterests;
    
    public ItemWatcher(final GridStorageCache cache, final IStackWatcherHost host) {
        this.myInterests = new HashSet<IAEStack>();
        this.gsc = cache;
        this.myObject = host;
    }
    
    public IStackWatcherHost getHost() {
        return this.myObject;
    }
    
    @Override
    public boolean add(final IAEStack e) {
        return !this.myInterests.contains(e) && this.myInterests.add(e.copy()) && this.gsc.getInterestManager().put(e, this);
    }
    
    @Override
    public boolean remove(final IAEStack o) {
        return this.myInterests.remove(o) && this.gsc.getInterestManager().remove(o, this);
    }
    
    @Override
    public void reset() {
        final Iterator<IAEStack> i = (Iterator<IAEStack>)this.myInterests.iterator();
        while (i.hasNext()) {
            this.gsc.getInterestManager().remove(i.next(), this);
            i.remove();
        }
    }
}
