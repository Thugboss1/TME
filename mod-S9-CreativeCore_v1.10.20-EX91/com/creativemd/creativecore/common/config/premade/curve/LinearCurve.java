// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.premade.curve;

import com.creativemd.creativecore.common.config.api.CreativeConfig;
import com.creativemd.creativecore.common.config.api.ICreativeConfig;

public class LinearCurve implements ICreativeConfig, Curve
{
    @CreativeConfig
    public double value;
    
    public LinearCurve(final double value) {
        this.value = value;
    }
    
    @Override
    public double valueAt(final double x) {
        return this.value;
    }
    
    @Override
    public void configured() {
    }
}
