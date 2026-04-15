// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.Collection;

public class EnergyUtils
{
    public static int distribute(final int amount, final Collection<IEnergyStorage> receivers) {
        int remainingEnergy = amount;
        final Set<IEnergyStorage> remainingReceivers = new HashSet<IEnergyStorage>(receivers);
        while (remainingEnergy > 0 && !remainingReceivers.isEmpty()) {
            final int energyAtStartOfIteration = remainingEnergy;
            final int portionPerReceiver = remainingEnergy / remainingReceivers.size();
            final Iterator<IEnergyStorage> iter = remainingReceivers.iterator();
            while (iter.hasNext()) {
                final IEnergyStorage receiver = iter.next();
                if (!receiver.canReceive()) {
                    iter.remove();
                }
                else {
                    final int transferred = receiver.receiveEnergy(portionPerReceiver, false);
                    remainingEnergy -= transferred;
                    if (transferred < portionPerReceiver) {
                        continue;
                    }
                    iter.remove();
                }
            }
            if (remainingEnergy >= energyAtStartOfIteration) {
                break;
            }
        }
        return Math.min(amount - remainingEnergy, amount);
    }
    
    public static IEnergyStorage restrict(final IEnergyStorage storage, final int insertLimit, final int extractLimit) {
        return (IEnergyStorage)new RatedEnergyStorage(storage, insertLimit, extractLimit);
    }
    
    public static IEnergyStorage join(final IEnergyStorage... storages) {
        return join(Arrays.asList(storages));
    }
    
    public static IEnergyStorage join(final List<? extends IEnergyStorage> storages) {
        return (IEnergyStorage)new CascadingEnergyStorage(storages);
    }
    
    private static class RatedEnergyStorage implements IEnergyStorage
    {
        private final IEnergyStorage delegate;
        private final int insertLimit;
        private final int extractLimit;
        
        public RatedEnergyStorage(final IEnergyStorage delegate, final int insertLimit, final int extractLimit) {
            this.delegate = delegate;
            this.insertLimit = insertLimit;
            this.extractLimit = extractLimit;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return this.delegate.receiveEnergy(Math.min(maxReceive, this.insertLimit), simulate);
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return this.delegate.extractEnergy(Math.min(maxExtract, this.extractLimit), simulate);
        }
        
        public int getEnergyStored() {
            return this.delegate.getEnergyStored();
        }
        
        public int getMaxEnergyStored() {
            return this.delegate.getMaxEnergyStored();
        }
        
        public boolean canExtract() {
            return this.extractLimit > 0 && this.delegate.canExtract();
        }
        
        public boolean canReceive() {
            return this.insertLimit > 0 && this.delegate.canReceive();
        }
    }
    
    private static class CascadingEnergyStorage implements IEnergyStorage
    {
        private final List<? extends IEnergyStorage> delegates;
        
        public CascadingEnergyStorage(final List<? extends IEnergyStorage> delegates) {
            this.delegates = delegates;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            int remaining = maxReceive;
            for (final IEnergyStorage delegate : this.delegates) {
                remaining -= delegate.receiveEnergy(remaining, simulate);
                if (remaining <= 0) {
                    return maxReceive;
                }
            }
            return Math.min(maxReceive - remaining, maxReceive);
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            int remaining = maxExtract;
            for (final IEnergyStorage delegate : this.delegates) {
                remaining -= delegate.extractEnergy(remaining, simulate);
                if (remaining <= 0) {
                    return maxExtract;
                }
            }
            return Math.min(maxExtract - remaining, maxExtract);
        }
        
        public int getEnergyStored() {
            return this.delegates.stream().mapToInt(IEnergyStorage::getEnergyStored).sum();
        }
        
        public int getMaxEnergyStored() {
            return this.delegates.stream().mapToInt(IEnergyStorage::getMaxEnergyStored).sum();
        }
        
        public boolean canExtract() {
            return this.delegates.stream().anyMatch(IEnergyStorage::canExtract);
        }
        
        public boolean canReceive() {
            return this.delegates.stream().anyMatch(IEnergyStorage::canReceive);
        }
    }
}
