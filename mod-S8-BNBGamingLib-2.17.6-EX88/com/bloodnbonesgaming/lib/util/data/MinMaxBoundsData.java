// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import net.minecraft.advancements.critereon.MinMaxBounds;

public class MinMaxBoundsData
{
    private Float min;
    private Float max;
    
    public MinMaxBounds buildBounds() {
        if (this.min == null && this.max == null) {
            return MinMaxBounds.field_192516_a;
        }
        return new MinMaxBounds(this.min, this.max);
    }
    
    public void setMinMax(final Float min, final Float max) {
        this.setMin(min);
        this.setMax(max);
    }
    
    public void setMin(final Float min) {
        this.min = min;
    }
    
    public void setMax(final Float max) {
        this.max = max;
    }
}
