// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerArchipelago extends BOPGenLayer
{
    private final int seaChance;
    
    public GenLayerArchipelago(final long seed, final int islandChance, final GenLayer parent) {
        super(seed);
        this.seaChance = islandChance;
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        final int[] parentVals = this.field_75909_a.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(areaX + x), (long)(areaY + y));
                out[x + y * areaWidth] = ((this.func_75902_a(this.seaChance) == 0) ? 0 : parentVals[x + y * areaWidth]);
            }
        }
        return out;
    }
}
