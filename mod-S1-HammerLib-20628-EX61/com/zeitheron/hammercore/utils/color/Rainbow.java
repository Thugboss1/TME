// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.color;

import net.minecraft.util.math.MathHelper;

public class Rainbow
{
    public static int doIt(final long offset, final long fullSycleInMilis) {
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;
        final long time = Math.abs(System.currentTimeMillis() + offset) % fullSycleInMilis;
        final long msPerSector = fullSycleInMilis / 3L;
        final int currentSector = MathHelper.func_76128_c(time / (double)msPerSector) + 1;
        final long sectorCenter = currentSector * msPerSector;
        final float sectorProgression = time % msPerSector / (float)msPerSector;
        float sectorDepth = sectorProgression * 2.0f;
        if (sectorDepth > 1.0f) {
            sectorDepth = 2.0f - sectorDepth;
        }
        if (currentSector == 1) {
            b = 1.0f - sectorProgression;
            r = 1.0f;
            g = sectorProgression;
        }
        else if (currentSector == 2) {
            r = 1.0f - sectorProgression;
            g = 1.0f;
            b = sectorProgression;
        }
        else if (currentSector == 3) {
            g = 1.0f - sectorProgression;
            b = 1.0f;
            r = sectorProgression;
        }
        return ColorHelper.packRGB(r, g, b);
    }
}
