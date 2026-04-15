// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.energy;

import java.util.Iterator;
import appeng.api.networking.energy.IEnergyGrid;
import java.util.HashSet;
import java.util.Set;
import appeng.api.networking.energy.IEnergyWatcherHost;
import appeng.me.cache.EnergyGridCache;
import appeng.api.networking.energy.IEnergyWatcher;

public class EnergyWatcher implements IEnergyWatcher
{
    private final EnergyGridCache gsc;
    private final IEnergyWatcherHost watcherHost;
    private final Set<EnergyThreshold> myInterests;
    
    public EnergyWatcher(final EnergyGridCache cache, final IEnergyWatcherHost host) {
        this.myInterests = new HashSet<EnergyThreshold>();
        this.gsc = cache;
        this.watcherHost = host;
    }
    
    public void post(final EnergyGridCache energyGridCache) {
        this.watcherHost.onThresholdPass(energyGridCache);
    }
    
    public IEnergyWatcherHost getHost() {
        return this.watcherHost;
    }
    
    @Override
    public boolean add(final double amount) {
        final EnergyThreshold eh = new EnergyThreshold(amount, this);
        return !this.myInterests.contains(eh) && this.gsc.registerEnergyInterest(eh) && this.myInterests.add(eh);
    }
    
    @Override
    public boolean remove(final double amount) {
        final EnergyThreshold eh = new EnergyThreshold(amount, this);
        return this.myInterests.remove(eh) && this.gsc.unregisterEnergyInterest(eh);
    }
    
    @Override
    public void reset() {
        final Iterator<EnergyThreshold> iterator = this.myInterests.iterator();
        while (iterator.hasNext()) {
            final EnergyThreshold threshold = iterator.next();
            this.gsc.unregisterEnergyInterest(threshold);
            iterator.remove();
        }
    }
}
