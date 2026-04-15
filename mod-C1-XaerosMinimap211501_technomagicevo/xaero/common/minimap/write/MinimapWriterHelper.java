// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.write;

public class MinimapWriterHelper
{
    void getGlowingColour(final int r, final int g, final int b, final int[] result) {
        final int total = r + g + b;
        final float minBrightness = 407.0f;
        final float brightener = Math.max(1.0f, minBrightness / total);
        result[0] = (int)(r * brightener);
        result[1] = (int)(g * brightener);
        result[2] = (int)(b * brightener);
    }
}
