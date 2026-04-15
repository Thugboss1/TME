// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.distributions;

public class DistributionUnderWater extends DistributionBase
{
    public DistributionUnderWater(final float maxChance) {
        super(DistributionHelpers.getUnderwaterDistribution(maxChance));
        this.bestHeight = 61;
    }
}
