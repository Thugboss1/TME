// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.premade.curve;

import com.creativemd.creativecore.common.config.premade.DecimalMinMax;
import com.creativemd.creativecore.common.config.premade.IntMinMax;
import java.util.Random;
import com.creativemd.creativecore.common.config.api.CreativeConfig;
import com.creativemd.creativecore.common.config.api.ICreativeConfig;

public class DecimalCurve implements ICreativeConfig, Curve
{
    @CreativeConfig
    public double min;
    @CreativeConfig
    public double minValue;
    @CreativeConfig
    public double max;
    @CreativeConfig
    public double maxValue;
    
    public DecimalCurve(final double min, final double minValue, final double max, final double maxValue) {
        this.min = min;
        this.minValue = minValue;
        this.max = max;
        this.maxValue = maxValue;
    }
    
    public DecimalCurve(final Random rand, final IntMinMax duration, final DecimalMinMax intensity) {
        this.min = 0.0;
        this.minValue = intensity.next(rand);
        this.max = duration.next(rand);
        this.maxValue = 0.0;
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
            double temp = this.min;
            this.min = this.max;
            this.max = temp;
            temp = this.minValue;
            this.minValue = this.maxValue;
            this.maxValue = temp;
        }
    }
}
