// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import biomesoplenty.common.world.SimplexNoise;
import net.minecraft.world.gen.layer.IntCache;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerRainfallNoise extends BOPGenLayer
{
    private final double xOffset;
    private final double yOffset;
    private final double scale;
    
    public GenLayerRainfallNoise(final long seed, final long worldSeed, final double scale) {
        super(seed);
        this.xOffset = (worldSeed >> 32) * 3.0E-6;
        this.yOffset = (worldSeed >> 32) * 4.0E-6;
        this.scale = scale;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(areaX + x), (long)(areaY + y));
                final double noiseVal = SimplexNoise.noise((areaX + x + this.xOffset) * this.scale, (areaY + y + this.yOffset) * this.scale);
                if (noiseVal < -0.637) {
                    out[x + y * areaWidth] = 0;
                }
                else if (noiseVal < -0.575) {
                    out[x + y * areaWidth] = 1;
                }
                else if (noiseVal < -0.465) {
                    out[x + y * areaWidth] = 2;
                }
                else if (noiseVal < -0.295) {
                    out[x + y * areaWidth] = 3;
                }
                else if (noiseVal < -0.148) {
                    out[x + y * areaWidth] = 4;
                }
                else if (noiseVal < -0.034) {
                    out[x + y * areaWidth] = 5;
                }
                else if (noiseVal < 0.132) {
                    out[x + y * areaWidth] = 6;
                }
                else if (noiseVal < 0.246) {
                    out[x + y * areaWidth] = 7;
                }
                else if (noiseVal < 0.4) {
                    out[x + y * areaWidth] = 8;
                }
                else if (noiseVal < 0.551) {
                    out[x + y * areaWidth] = 9;
                }
                else if (noiseVal < 0.634) {
                    out[x + y * areaWidth] = 10;
                }
                else {
                    out[x + y * areaWidth] = 11;
                }
            }
        }
        return out;
    }
}
