// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.gen.layer.IntCache;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerAllSame extends BOPGenLayer
{
    private final int val;
    
    public GenLayerAllSame(final long seed, final int val) {
        super(seed);
        this.val = val;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(areaX + x), (long)(areaY + y));
                out[x + y * areaWidth] = this.val;
            }
        }
        return out;
    }
}
