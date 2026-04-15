// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.distributions;

public abstract class DistributionBase
{
    private float[] distribution;
    protected int bestHeight;
    
    public DistributionBase(final float[] distribution) {
        this.distribution = distribution;
    }
    
    public float[] getDistribution() {
        return this.distribution;
    }
    
    public int getBestHeight() {
        return this.bestHeight;
    }
}
