// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.backo;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Backoff
{
    private long ms;
    private long max;
    private int factor;
    private double jitter;
    private int attempts;
    
    public Backoff() {
        this.ms = 100L;
        this.max = 10000L;
        this.factor = 2;
    }
    
    public long duration() {
        BigInteger ms = BigInteger.valueOf(this.ms).multiply(BigInteger.valueOf(this.factor).pow(this.attempts++));
        if (this.jitter != 0.0) {
            final double rand = Math.random();
            final BigInteger deviation = BigDecimal.valueOf(rand).multiply(BigDecimal.valueOf(this.jitter)).multiply(new BigDecimal(ms)).toBigInteger();
            ms = ((((int)Math.floor(rand * 10.0) & 0x1) == 0x0) ? ms.subtract(deviation) : ms.add(deviation));
        }
        return ms.min(BigInteger.valueOf(this.max)).longValue();
    }
    
    public void reset() {
        this.attempts = 0;
    }
    
    public Backoff setMin(final long min) {
        this.ms = min;
        return this;
    }
    
    public Backoff setMax(final long max) {
        this.max = max;
        return this;
    }
    
    public Backoff setFactor(final int factor) {
        this.factor = factor;
        return this;
    }
    
    public Backoff setJitter(final double jitter) {
        this.jitter = jitter;
        return this;
    }
    
    public int getAttempts() {
        return this.attempts;
    }
}
