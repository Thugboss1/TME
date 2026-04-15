// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerRaggedEdges extends BOPGenLayer
{
    public GenLayerRaggedEdges(final long seed, final GenLayer parent) {
        super(seed);
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int outerWidth = areaWidth + 2;
        final int outerHeight = areaHeight + 2;
        final int[] parentVals = this.field_75909_a.func_75904_a(areaX - 1, areaY - 1, outerWidth, outerHeight);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                final int northWestVal = parentVals[x + 0 + (y + 0) * outerWidth];
                final int northEastVal = parentVals[x + 2 + (y + 0) * outerWidth];
                final int southWestVal = parentVals[x + 0 + (y + 2) * outerWidth];
                final int southEastVal = parentVals[x + 2 + (y + 2) * outerWidth];
                final int centerVal = parentVals[x + 1 + (y + 1) * outerWidth];
                this.func_75903_a((long)(x + areaX), (long)(y + areaY));
                if (centerVal == 0 && (northWestVal != 0 || northEastVal != 0 || southWestVal != 0 || southEastVal != 0)) {
                    if (this.func_75902_a(3) == 0) {
                        int counter = 1;
                        int replacement = 1;
                        if (northWestVal != 0 && this.func_75902_a(counter++) == 0) {
                            replacement = northWestVal;
                        }
                        if (northEastVal != 0 && this.func_75902_a(counter++) == 0) {
                            replacement = northEastVal;
                        }
                        if (southWestVal != 0 && this.func_75902_a(counter++) == 0) {
                            replacement = southWestVal;
                        }
                        if (southEastVal != 0 && this.func_75902_a(counter++) == 0) {
                            replacement = southEastVal;
                        }
                        out[x + y * areaWidth] = replacement;
                    }
                    else {
                        out[x + y * areaWidth] = 0;
                    }
                }
                else if (centerVal > 0 && (northWestVal == 0 || northEastVal == 0 || southWestVal == 0 || southEastVal == 0)) {
                    out[x + y * areaWidth] = ((this.func_75902_a(5) == 0) ? 0 : centerVal);
                }
                else {
                    out[x + y * areaWidth] = centerVal;
                }
            }
        }
        return out;
    }
}
