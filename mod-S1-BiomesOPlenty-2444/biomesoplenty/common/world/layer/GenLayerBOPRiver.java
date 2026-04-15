// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerBOPRiver extends BOPGenLayer
{
    public GenLayerBOPRiver(final long seed, final GenLayer parent) {
        super(seed);
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int areaX_ = areaX - 1;
        final int areaY_ = areaY - 1;
        final int areaWidth_ = areaWidth + 2;
        final int areaHeight_ = areaHeight + 2;
        final int[] parentVals = this.field_75909_a.func_75904_a(areaX_, areaY_, areaWidth_, areaHeight_);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                final int westVal = this.mod2(parentVals[x + 0 + (y + 1) * areaWidth_]);
                final int eastVal = this.mod2(parentVals[x + 2 + (y + 1) * areaWidth_]);
                final int northVal = this.mod2(parentVals[x + 1 + (y + 0) * areaWidth_]);
                final int southVal = this.mod2(parentVals[x + 1 + (y + 2) * areaWidth_]);
                final int val = this.mod2(parentVals[x + 1 + (y + 1) * areaWidth_]);
                if (val == westVal && val == northVal && val == eastVal && val == southVal) {
                    out[x + y * areaWidth] = -1;
                }
                else {
                    out[x + y * areaWidth] = Biome.func_185362_a(Biomes.field_76781_i);
                }
            }
        }
        return out;
    }
    
    private int mod2(final int a) {
        return (a >= 2) ? (2 + (a & 0x1)) : a;
    }
}
