// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.immersiveflux;

public class FluxStorageAdvanced extends FluxStorage
{
    int averageInsertion;
    int averageExtraction;
    double averageDecayFactor;
    
    public FluxStorageAdvanced(final int capacity, final int limitReceive, final int limitExtract) {
        super(capacity, limitReceive, limitExtract);
        this.averageInsertion = 0;
        this.averageExtraction = 0;
        this.averageDecayFactor = 0.5;
    }
    
    public FluxStorageAdvanced(final int capacity, final int limitTransfer) {
        super(capacity, limitTransfer);
        this.averageInsertion = 0;
        this.averageExtraction = 0;
        this.averageDecayFactor = 0.5;
    }
    
    public FluxStorageAdvanced(final int capacity) {
        super(capacity, capacity, capacity);
        this.averageInsertion = 0;
        this.averageExtraction = 0;
        this.averageDecayFactor = 0.5;
    }
    
    @Override
    public int receiveEnergy(final int energy, final boolean simulate) {
        final int received = super.receiveEnergy(energy, simulate);
        if (!simulate) {
            this.averageInsertion = (int)Math.round(this.averageInsertion * this.averageDecayFactor + received * (1.0 - this.averageDecayFactor));
        }
        return received;
    }
    
    @Override
    public int extractEnergy(final int energy, final boolean simulate) {
        final int extracted = super.extractEnergy(energy, simulate);
        if (!simulate) {
            this.averageExtraction = (int)Math.round(this.averageExtraction * this.averageDecayFactor + extracted * (1.0 - this.averageDecayFactor));
        }
        return extracted;
    }
    
    public int getAverageInsertion() {
        return this.averageInsertion;
    }
    
    public int getAverageExtraction() {
        return this.averageExtraction;
    }
    
    public FluxStorageAdvanced setDecayFactor(final double factor) {
        this.averageDecayFactor = factor;
        return this;
    }
}
