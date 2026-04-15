// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.gif;

import net.minecraft.util.ResourceLocation;

public class GLGifInfo
{
    public final ResourceLocation[] tex;
    public final int width;
    public final int height;
    public final int[] delay;
    public long[] frameDelAI;
    public long lastFrameDel;
    
    public GLGifInfo(final ResourceLocation[] tex, final int width, final int height, final int[] delay) {
        this.tex = tex;
        this.width = width;
        this.height = height;
        this.delay = delay;
        this.initDelayInfo();
    }
    
    public void initDelayInfo() {
        long td = 0L;
        this.frameDelAI = new long[this.delay.length];
        for (int i = 0; i < this.delay.length; ++i) {
            final long dm = this.delay[i] * 10L;
            td += dm;
            this.frameDelAI[i] = td;
        }
        this.lastFrameDel = td;
    }
    
    public int getFrameFromMS(long time) {
        int frame;
        for (time %= this.lastFrameDel, frame = 0; frame < this.frameDelAI.length && time >= this.frameDelAI[frame]; ++frame) {}
        return frame % this.delay.length;
    }
}
