// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math;

import java.util.Random;

public class OpenPerlinNoise
{
    private final OpenSimplexNoise[] noiseLevels;
    private final int levels;
    
    public OpenPerlinNoise(final Random seed, final int levelsIn) {
        this.levels = levelsIn;
        this.noiseLevels = new OpenSimplexNoise[levelsIn];
        for (int i = 0; i < levelsIn; ++i) {
            this.noiseLevels[i] = new OpenSimplexNoise(seed);
        }
    }
    
    public double getValue(final double x, final double y) {
        double d0 = 0.0;
        double d2 = 1.0;
        for (int i = 0; i < this.levels; ++i) {
            d0 += this.noiseLevels[i].eval(x * d2, y * d2) / d2;
            d2 /= 2.0;
        }
        return d0;
    }
    
    public double getValue(final double x, final double y, final double z) {
        double d0 = 0.0;
        double d2 = 1.0;
        for (int i = 0; i < this.levels; ++i) {
            d0 += this.noiseLevels[i].eval(x * d2, y * d2, z * d2) / d2;
            d2 /= 2.0;
        }
        return d0;
    }
}
