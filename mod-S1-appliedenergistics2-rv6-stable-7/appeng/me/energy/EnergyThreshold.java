// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.energy;

import appeng.api.networking.energy.IEnergyWatcher;

public class EnergyThreshold implements Comparable<EnergyThreshold>
{
    private final double threshold;
    private final IEnergyWatcher watcher;
    private final int watcherHash;
    
    public EnergyThreshold(final double lim, final IEnergyWatcher watcher) {
        this.threshold = lim;
        this.watcher = watcher;
        this.watcherHash = watcher.hashCode();
    }
    
    public EnergyThreshold(final double lim, final int bound) {
        this.threshold = lim;
        this.watcher = null;
        this.watcherHash = bound;
    }
    
    public IEnergyWatcher getEnergyWatcher() {
        return this.watcher;
    }
    
    @Override
    public int compareTo(final EnergyThreshold o) {
        final int a = Double.compare(this.threshold, o.threshold);
        if (a == 0) {
            return Integer.compare(this.watcherHash, o.watcherHash);
        }
        return a;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        final long temp = Double.doubleToLongBits(this.threshold);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        result = 31 * result + ((this.watcher == null) ? 0 : this.watcher.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final EnergyThreshold other = (EnergyThreshold)obj;
        if (Double.doubleToLongBits(this.threshold) != Double.doubleToLongBits(other.threshold)) {
            return false;
        }
        if (this.watcher == null) {
            if (other.watcher != null) {
                return false;
            }
        }
        else if (!this.watcher.equals(other.watcher)) {
            return false;
        }
        return true;
    }
}
