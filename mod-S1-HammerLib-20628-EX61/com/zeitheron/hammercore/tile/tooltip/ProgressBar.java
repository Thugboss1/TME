// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip;

public class ProgressBar
{
    protected long maxValue;
    protected long value;
    public eNumberFormat numberFormat;
    public String prefix;
    public String suffix;
    public int backgroundColor;
    public int borderColor;
    public int filledMainColor;
    public int filledAlternateColor;
    
    public ProgressBar(final long maxValue) {
        this.maxValue = 100L;
        this.value = 0L;
        if (maxValue < 1L) {
            throw new IndexOutOfBoundsException("maxValue");
        }
        this.maxValue = maxValue;
    }
    
    public float getProgress() {
        return (float)this.value;
    }
    
    public long getMaxValue() {
        return this.maxValue;
    }
    
    public ProgressBar setMaxValue(final long maxValue) {
        if (maxValue < 1L) {
            throw new IndexOutOfBoundsException("maxValue");
        }
        this.maxValue = maxValue;
        return this;
    }
    
    public int getProgressPercent() {
        return (int)Math.round(this.value / (double)this.maxValue * 100.0);
    }
    
    public ProgressBar setProgress(long value) {
        if (value < 0L) {
            value = 0L;
        }
        if (value > this.maxValue) {
            value = this.maxValue;
        }
        this.value = value;
        return this;
    }
}
