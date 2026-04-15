// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.premade.curve;

import com.creativemd.creativecore.common.config.api.CreativeConfig;
import com.creativemd.creativecore.common.config.api.ICreativeConfig;

public class IntCurve implements ICreativeConfig, Curve
{
    @CreativeConfig
    public int min;
    @CreativeConfig
    public int minValue;
    @CreativeConfig
    public int max;
    @CreativeConfig
    public int maxValue;
    
    public IntCurve(final int min, final int minValue, final int max, final int maxValue) {
        this.min = min;
        this.minValue = minValue;
        this.max = max;
        this.maxValue = maxValue;
    }
    
    @Override
    public double valueAt(final double x) {
        if (x <= this.min) {
            return this.minValue;
        }
        if (x >= this.max) {
            return this.maxValue;
        }
        final double percent = (x - this.min) / (this.max - this.min);
        return (this.maxValue - this.minValue) * percent + this.minValue;
    }
    
    @Override
    public void configured() {
        if (this.min > this.max) {
            int temp = this.min;
            this.min = this.max;
            this.max = temp;
            temp = this.minValue;
            this.minValue = this.maxValue;
            this.maxValue = temp;
        }
    }
}
