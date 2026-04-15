// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.math;

public class RunningAverage
{
    private final int[] samples;
    private int pointer;
    
    public RunningAverage(final int sampleSize) {
        this.samples = new int[sampleSize];
        this.pointer = 0;
    }
    
    public int calculateAndCycle(final int newSample) {
        int result = 0;
        for (final int sample : this.samples) {
            result += sample;
        }
        this.samples[this.pointer = (this.pointer + 1) % this.samples.length] = newSample;
        return Math.round(result / (float)this.samples.length);
    }
}
