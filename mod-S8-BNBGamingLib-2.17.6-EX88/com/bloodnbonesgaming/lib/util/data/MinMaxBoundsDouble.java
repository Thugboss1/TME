// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import net.minecraft.advancements.critereon.MinMaxBounds;

public class MinMaxBoundsDouble extends MinMaxBounds
{
    public static final MinMaxBoundsDouble UNBOUNDED;
    private final Double minD;
    private final Double maxD;
    
    public MinMaxBoundsDouble(final Double min, final Double max) {
        super((min != null) ? Float.valueOf(min.floatValue()) : null, (max != null) ? Float.valueOf(max.floatValue()) : null);
        this.minD = min;
        this.maxD = max;
    }
    
    public boolean test(final double value) {
        return (this.minD == null || this.minD <= value) && (this.maxD == null || this.maxD >= value);
    }
    
    static {
        UNBOUNDED = new MinMaxBoundsDouble(null, null);
    }
}
