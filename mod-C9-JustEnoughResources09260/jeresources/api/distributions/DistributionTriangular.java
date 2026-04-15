// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.distributions;

public class DistributionTriangular extends DistributionBase
{
    public DistributionTriangular(final int midY, final int range, final float maxChance) {
        super(DistributionHelpers.getTriangularDistribution(midY, range, maxChance));
        this.bestHeight = midY;
    }
}
