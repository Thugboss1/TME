// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.premade;

import java.util.Random;
import com.creativemd.creativecore.common.config.api.CreativeConfig;
import com.creativemd.creativecore.common.config.api.ICreativeConfig;

public class IntMinMax implements ICreativeConfig
{
    @CreativeConfig
    public int min;
    @CreativeConfig
    public int max;
    
    public IntMinMax(final int min, final int max) {
        this.min = min;
        this.max = max;
    }
    
    public int next(final Random rand) {
        if (this.min == this.max) {
            return this.min;
        }
        return this.min + rand.nextInt(this.max - this.min);
    }
    
    @Override
    public void configured() {
        if (this.min > this.max) {
            final int temp = this.min;
            this.min = this.max;
            this.max = temp;
        }
    }
    
    public int spanLength() {
        return this.max - this.min;
    }
}
