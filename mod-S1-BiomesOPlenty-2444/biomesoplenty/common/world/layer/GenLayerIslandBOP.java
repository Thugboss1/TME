// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerIslandBOP extends BOPGenLayer
{
    private final int islandChance;
    
    public GenLayerIslandBOP(final long seed, final int islandChance) {
        this(seed, islandChance, null);
    }
    
    public GenLayerIslandBOP(final long seed, final int islandChance, final GenLayer parent) {
        super(seed);
        this.islandChance = islandChance;
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        if (this.field_75909_a == null) {
            for (int y = 0; y < areaHeight; ++y) {
                for (int x = 0; x < areaWidth; ++x) {
                    this.func_75903_a((long)(areaX + x), (long)(areaY + y));
                    out[x + y * areaWidth] = ((this.func_75902_a(this.islandChance) == 0) ? 1 : 0);
                }
            }
            if (areaX > -areaWidth && areaX <= 0 && areaY > -areaHeight && areaY <= 0) {
                out[-areaX + -areaY * areaWidth] = 1;
            }
        }
        else {
            final int[] parentVals = this.field_75909_a.func_75904_a(areaX, areaY, areaWidth, areaHeight);
            for (int y2 = 0; y2 < areaHeight; ++y2) {
                for (int x2 = 0; x2 < areaWidth; ++x2) {
                    this.func_75903_a((long)(areaX + x2), (long)(areaY + y2));
                    out[x2 + y2 * areaWidth] = ((parentVals[x2 + y2 * areaWidth] == 0) ? ((this.func_75902_a(this.islandChance) == 0) ? 1 : 0) : parentVals[x2 + y2 * areaWidth]);
                }
            }
        }
        return out;
    }
}
