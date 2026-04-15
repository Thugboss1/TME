// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

public abstract class SplitInfo<TYPE extends Number & Comparable<TYPE>>
{
    protected int toSplitAmong;
    public boolean amountPerChanged;
    
    private SplitInfo(final int totalTargets) {
        this.amountPerChanged = false;
        this.toSplitAmong = totalTargets;
    }
    
    public abstract void send(final TYPE p0);
    
    public abstract TYPE getAmountPerTarget();
    
    public abstract TYPE getTotalSent();
    
    public static class IntegerSplitInfo extends SplitInfo<Integer>
    {
        private int amountToSplit;
        private int amountPerTarget;
        private int sentSoFar;
        
        public IntegerSplitInfo(final int amountToSplit, final int totalTargets) {
            super(totalTargets, null);
            this.amountToSplit = amountToSplit;
            this.amountPerTarget = ((this.toSplitAmong == 0) ? 0 : (amountToSplit / this.toSplitAmong));
            this.sentSoFar = 0;
        }
        
        @Override
        public void send(final Integer amountNeeded) {
            this.amountToSplit -= amountNeeded;
            this.sentSoFar += amountNeeded;
            --this.toSplitAmong;
            if (amountNeeded != this.amountPerTarget && this.toSplitAmong != 0) {
                final int amountPerLast = this.amountPerTarget;
                this.amountPerTarget = this.amountToSplit / this.toSplitAmong;
                if (!this.amountPerChanged && this.amountPerTarget != amountPerLast) {
                    this.amountPerChanged = true;
                }
            }
        }
        
        @Override
        public Integer getAmountPerTarget() {
            return this.amountPerTarget;
        }
        
        @Override
        public Integer getTotalSent() {
            return this.sentSoFar;
        }
    }
    
    public static class DoubleSplitInfo extends SplitInfo<Double>
    {
        private double amountToSplit;
        private double amountPerTarget;
        private double sentSoFar;
        
        public DoubleSplitInfo(final double amountToSplit, final int totalTargets) {
            super(totalTargets, null);
            this.amountToSplit = amountToSplit;
            this.amountPerTarget = ((this.toSplitAmong == 0) ? 0.0 : (amountToSplit / this.toSplitAmong));
            this.sentSoFar = 0.0;
        }
        
        @Override
        public void send(final Double amountNeeded) {
            this.amountToSplit -= amountNeeded;
            this.sentSoFar += amountNeeded;
            --this.toSplitAmong;
            if (amountNeeded != this.amountPerTarget && this.toSplitAmong != 0) {
                final double amountPerLast = this.amountPerTarget;
                this.amountPerTarget = this.amountToSplit / this.toSplitAmong;
                if (!this.amountPerChanged && this.amountPerTarget != amountPerLast) {
                    this.amountPerChanged = true;
                }
            }
        }
        
        @Override
        public Double getAmountPerTarget() {
            return this.amountPerTarget;
        }
        
        @Override
        public Double getTotalSent() {
            return this.sentSoFar;
        }
    }
}
