// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.iterators;

import appeng.api.util.AEPartLocation;
import appeng.api.networking.IGridHost;
import appeng.api.networking.IGridNode;
import java.util.Iterator;

public final class ProxyNodeIterator implements Iterator<IGridNode>
{
    private final Iterator<IGridHost> hosts;
    
    public ProxyNodeIterator(final Iterator<IGridHost> hosts) {
        this.hosts = hosts;
    }
    
    @Override
    public boolean hasNext() {
        return this.hosts.hasNext();
    }
    
    @Override
    public IGridNode next() {
        final IGridHost host = this.hosts.next();
        return host.getGridNode(AEPartLocation.INTERNAL);
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
