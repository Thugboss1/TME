// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.audio;

public class AudioSampleHelper
{
    public static float getRMS(final float[] samples) {
        float rms = 0.0f;
        for (final float sample : samples) {
            rms += sample * sample;
        }
        return (float)Math.sqrt(rms / samples.length);
    }
    
    public static float[] intoSamples(final byte[] data, final int len, final float[] sampleBuf) {
        int sample;
        for (int i = 0, s = 0; i < len; sample |= (data[i++] & 0xFF), sampleBuf[s++] = (sample |= data[i++] << 8) / 32768.0f) {
            sample = 0;
        }
        return sampleBuf;
    }
    
    public static float[] asSamples(final byte[] data, final int len) {
        return intoSamples(data, len, new float[len / 2]);
    }
}
