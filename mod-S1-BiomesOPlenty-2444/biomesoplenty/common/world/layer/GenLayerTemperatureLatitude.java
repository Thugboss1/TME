// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.layer.IntCache;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerTemperatureLatitude extends BOPGenLayer
{
    private double period;
    private double halfPeriod;
    private int offset;
    private double offsetVariation;
    private double amplitude;
    
    public GenLayerTemperatureLatitude(final long seed, final double halfPeriod, final long worldSeed) {
        super(seed);
        this.period = halfPeriod * 2.0;
        this.halfPeriod = halfPeriod;
        this.offset = (int)(worldSeed % (int)(this.period * 2.0));
        this.offsetVariation = halfPeriod / 10.0;
        this.amplitude = 8.9999 / halfPeriod;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                final int X = x + areaX;
                final int Y = y + areaY;
                this.func_75903_a((long)X, (long)Y);
                final double Yoffset = Y + this.offset + (this.func_75902_a(1001) - 500) * this.offsetVariation / 500.0;
                out[x + y * areaWidth] = MathHelper.func_76128_c(this.amplitude * Math.abs(Math.abs(Yoffset % this.period) - this.halfPeriod));
            }
        }
        return out;
    }
}
