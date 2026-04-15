// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math;

import com.zeitheron.hammercore.lib.zlib.utils.Timer;

public class DecimalAnimation
{
    public final Timer timer;
    public boolean sine;
    public float prevVal;
    public float val;
    
    public DecimalAnimation(final float tps, final boolean sine) {
        this.timer = new Timer(tps);
        this.sine = sine;
    }
    
    public void setVal(final float val) {
        this.prevVal = this.getActualValue();
        this.val = val;
        this.timer.resetTimer();
    }
    
    public float getActualValue() {
        this.timer.advanceTime();
        return this.prevVal + (this.val - this.prevVal) * (this.sine ? ((float)Math.sin(Math.toRadians(this.timer.partialTime * 90.0f))) : this.timer.partialTime);
    }
}
