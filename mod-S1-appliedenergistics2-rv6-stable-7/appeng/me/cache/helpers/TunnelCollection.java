// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache.helpers;

import appeng.util.iterators.NullIterator;
import java.util.Iterator;
import java.util.Collection;
import appeng.parts.p2p.PartP2PTunnel;

public class TunnelCollection<T extends PartP2PTunnel> implements Iterable<T>
{
    private final Class clz;
    private Collection<T> tunnelSources;
    
    public TunnelCollection(final Collection<T> src, final Class c) {
        this.tunnelSources = src;
        this.clz = c;
    }
    
    public void setSource(final Collection<T> c) {
        this.tunnelSources = c;
    }
    
    public boolean isEmpty() {
        return !this.iterator().hasNext();
    }
    
    @Override
    public Iterator<T> iterator() {
        if (this.tunnelSources == null) {
            return new NullIterator<T>();
        }
        return new TunnelIterator<T>(this.tunnelSources, this.clz);
    }
    
    public boolean matches(final Class<? extends PartP2PTunnel> c) {
        return this.clz == c;
    }
    
    public Class<? extends PartP2PTunnel> getClz() {
        return this.clz;
    }
    
    public int size() {
        return (this.tunnelSources == null) ? 0 : this.tunnelSources.size();
    }
}
