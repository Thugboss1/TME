// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip;

public class SimpleProgressBar extends ProgressBar
{
    public static final int QUAL = 100000;
    
    public SimpleProgressBar() {
        super(100000L);
    }
    
    @Override
    public long getMaxValue() {
        return 100000L;
    }
    
    @Override
    public SimpleProgressBar setMaxValue(final long maxValue) {
        return this;
    }
    
    @Override
    public int getProgressPercent() {
        return (int)Math.round(this.value / 100000.0f * 100.0);
    }
    
    @Override
    public ProgressBar setProgress(final long value) {
        throw new UnsupportedOperationException("Cannot set long progress in simple progress bars!");
    }
    
    public SimpleProgressBar setProgress(float value) {
        if (value < 0.0f) {
            value = 0.0f;
        }
        if (value > this.maxValue) {
            value = (float)this.maxValue;
        }
        this.value = (long)(value * 100000.0f);
        return this;
    }
}
