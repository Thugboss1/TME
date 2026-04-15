// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.distributions;

public class DistributionSquare extends DistributionBase
{
    public DistributionSquare(final int minY, final int maxY, final float chance) {
        super(DistributionHelpers.getSquareDistribution(Math.max(minY, 0), Math.min(maxY, 255), chance));
        this.bestHeight = (minY + maxY) / 2;
    }
    
    public DistributionSquare(final int min0, final int minY, final int maxY, final int max0, final float chance) {
        super(DistributionHelpers.getRoundedSquareDistribution(Math.max(min0, 0), Math.max(minY, 0), Math.min(maxY, 255), Math.min(max0, 255), chance));
        this.bestHeight = DistributionHelpers.calculateMeanLevel(this.getDistribution(), (minY + maxY) / 2);
    }
    
    public DistributionSquare(final int veinCount, final int veinSize, final int minY, final int maxY) {
        this(minY - veinSize / 2, minY, maxY, maxY + veinSize / 2, DistributionHelpers.calculateChance(veinCount, veinSize, minY, maxY));
    }
}
