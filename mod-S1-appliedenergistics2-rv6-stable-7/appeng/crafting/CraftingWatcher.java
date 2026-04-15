// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import java.util.Iterator;
import java.util.HashSet;
import appeng.api.storage.data.IAEStack;
import java.util.Set;
import appeng.api.networking.crafting.ICraftingWatcherHost;
import appeng.me.cache.CraftingGridCache;
import appeng.api.networking.crafting.ICraftingWatcher;

public class CraftingWatcher implements ICraftingWatcher
{
    private final CraftingGridCache gsc;
    private final ICraftingWatcherHost host;
    private final Set<IAEStack> myInterests;
    
    public CraftingWatcher(final CraftingGridCache cache, final ICraftingWatcherHost host) {
        this.myInterests = new HashSet<IAEStack>();
        this.gsc = cache;
        this.host = host;
    }
    
    public ICraftingWatcherHost getHost() {
        return this.host;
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
