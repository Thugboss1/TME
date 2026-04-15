// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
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
    
    @ScriptMethodDocumentation(usage = "Sets the min and max.")
    public void setMinMax(final float min, final float max) {
        this.setMin(min);
        this.setMax(max);
    }
    
    @ScriptMethodDocumentation(usage = "Sets the min.")
    public void setMin(final float min) {
        this.min = min;
    }
    
    @ScriptMethodDocumentation(usage = "Sets the max.")
    public void setMax(final float max) {
        this.max = max;
    }
}
