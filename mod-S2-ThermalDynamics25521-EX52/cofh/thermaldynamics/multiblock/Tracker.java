// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import java.util.Arrays;

public class Tracker
{
    private static final byte MEMORY = 101;
    private static final double AVG_MULTIPLIER = 0.01;
    public static final short LIFESPAN = 3600;
    byte i;
    short life;
    final int[] mem;
    final long[] memIn;
    final long[] memOut;
    
    public Tracker(final int n) {
        this.i = 0;
        this.life = 0;
        this.mem = new int[101];
        this.memIn = new long[101];
        this.memOut = new long[101];
        Arrays.fill(this.mem, n);
    }
    
    public void newTick(final int n) {
        ++this.i;
        ++this.life;
        if (this.i >= 101) {
            this.i = 0;
        }
        this.mem[this.i] = n;
        this.memIn[this.i] = 0L;
        this.memOut[this.i] = 0L;
    }
    
    public void stuffIn(final int n) {
        final long[] memIn = this.memIn;
        final byte i = this.i;
        memIn[i] += n;
    }
    
    public void stuffOut(final int n) {
        final long[] memOut = this.memOut;
        final byte i = this.i;
        memOut[i] += n;
    }
    
    public double avgStuff() {
        double v = 0.0;
        for (int j = 0; j < this.mem.length; ++j) {
            if (this.i != j) {
                final int m = this.mem[j];
                v += m;
            }
        }
        return v * 0.01;
    }
    
    public double avgStuffIn() {
        return this.getUnsignedLongAverage(this.memIn);
    }
    
    public double avgStuffOut() {
        return this.getUnsignedLongAverage(this.memOut);
    }
    
    public double getUnsignedLongAverage(final long[] arr) {
        double v = 0.0;
        for (int j = 0; j < arr.length; ++j) {
            if (j != this.i) {
                final long m = arr[j];
                if (m < 0L) {
                    double dValue = (double)(m & Long.MAX_VALUE);
                    dValue += 9.223372036854776E18;
                    v += dValue;
                }
                else {
                    v += m;
                }
            }
        }
        return v * 0.01;
    }
}
