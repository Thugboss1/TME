// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math;

import java.util.ArrayList;
import java.util.List;
import java.util.BitSet;

public class RangedBitSet
{
    protected BitSet set;
    protected int min;
    protected int max;
    
    public RangedBitSet(final int min, final int max) {
        this.min = min;
        this.max = max;
        if (min >= max) {
            throw new IllegalArgumentException("min has to be smaller than max!");
        }
        this.set = new BitSet(max - min);
    }
    
    public int getMin() {
        return this.min;
    }
    
    public int getMax() {
        return this.max;
    }
    
    public void add(final int value) {
        if (value >= this.min && value <= this.max) {
            this.set.set(value - this.min, true);
        }
    }
    
    public List<BitRange> getRanges() {
        final List<BitRange> ranges = new ArrayList<BitRange>();
        int nextIndex;
        for (int index = 0; index < this.max - this.min; index = nextIndex) {
            nextIndex = this.set.nextSetBit(index + 1);
            if (nextIndex == -1) {
                nextIndex = this.max - this.min;
            }
            ranges.add(new BitRange(index + this.min, nextIndex + this.min));
        }
        return ranges;
    }
    
    public static class BitRange
    {
        public final int min;
        public final int max;
        
        public BitRange(final int min, final int max) {
            this.min = min;
            this.max = max;
        }
    }
}
