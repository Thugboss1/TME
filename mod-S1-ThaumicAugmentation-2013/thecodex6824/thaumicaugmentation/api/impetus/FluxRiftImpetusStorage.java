// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus;

import thaumcraft.common.entities.EntityFluxRift;
import java.lang.ref.WeakReference;

public class FluxRiftImpetusStorage implements IImpetusStorage
{
    protected static final int MAX_SIZE = 200;
    protected WeakReference<EntityFluxRift> rift;
    
    public FluxRiftImpetusStorage() {
        this.rift = new WeakReference<EntityFluxRift>(null);
    }
    
    public FluxRiftImpetusStorage(final EntityFluxRift rift) {
        this.rift = new WeakReference<EntityFluxRift>(rift);
    }
    
    public void bindToRift(final EntityFluxRift rift) {
        this.rift = new WeakReference<EntityFluxRift>(rift);
    }
    
    @Override
    public boolean canExtract() {
        return this.rift.get() != null;
    }
    
    @Override
    public boolean canReceive() {
        return this.rift.get() != null;
    }
    
    protected long calcTotalRiftEnergy(int size) {
        size = Math.min(size, 200);
        long total = 0L;
        for (int i = 1; i <= size; ++i) {
            total += this.calcEnergyThisSize(size);
        }
        return total;
    }
    
    protected long calcEnergyThisSize(final int size) {
        return Math.round(0.5 * (Math.pow(2.718281828459045, -Math.pow(size - 172, 2.0) / 11250.0) * size)) + 1L;
    }
    
    @Override
    public long getEnergyStored() {
        final EntityFluxRift r = this.rift.get();
        if (r != null) {
            return this.calcTotalRiftEnergy(r.getRiftSize());
        }
        return 0L;
    }
    
    @Override
    public long getMaxEnergyStored() {
        if (this.rift.get() != null) {
            return this.calcTotalRiftEnergy(200);
        }
        return 0L;
    }
    
    @Override
    public long extractEnergy(final long maxToExtract, final boolean simulate) {
        final EntityFluxRift r = this.rift.get();
        if (r != null && r.getRiftSize() > 0) {
            final long toExtract = Math.min(this.calcEnergyThisSize(Math.min(r.getRiftSize(), 200)), maxToExtract);
            if (!simulate) {
                r.setRiftSize(r.getRiftSize() - 1);
                r.setRiftStability(r.getRiftStability() - 1.0f);
            }
            return toExtract;
        }
        return 0L;
    }
    
    @Override
    public long receiveEnergy(final long maxToReceive, final boolean simulate) {
        final EntityFluxRift r = this.rift.get();
        if (r == null || r.getRiftSize() >= 200) {
            return 0L;
        }
        final long required = this.calcEnergyThisSize(r.getRiftSize() + 1);
        final long toReceive = Math.min(maxToReceive, required);
        if (toReceive >= required) {
            if (!simulate) {
                r.setRiftSize(r.getRiftSize() + 1);
            }
            return required;
        }
        return 0L;
    }
}
