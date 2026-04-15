// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math;

public class SmoothValue
{
    protected double aimed;
    protected double current;
    protected double before;
    protected long timestamp;
    public final long time;
    
    public SmoothValue(final long time, final double initalValue) {
        this.time = time;
        this.setStart(initalValue);
    }
    
    public SmoothValue(final long time) {
        this(time, 0.0);
    }
    
    public void setStart(final double value) {
        this.aimed = value;
        this.current = value;
        this.before = value;
        this.timestamp = 0L;
    }
    
    public void set(final double value) {
        this.timestamp = System.currentTimeMillis();
        this.aimed = value;
        this.before = this.current;
    }
    
    public void tick() {
        if (this.timestamp != 0L) {
            if (this.timestamp + this.time <= System.currentTimeMillis()) {
                this.current = this.aimed;
                this.before = this.current;
                this.timestamp = 0L;
            }
            else {
                this.current = this.before + (this.aimed - this.before) * ((System.currentTimeMillis() - this.timestamp) / (double)this.time);
            }
        }
    }
    
    public double current() {
        return this.current;
    }
    
    public double aimed() {
        return this.aimed;
    }
}
