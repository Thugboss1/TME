// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import java.util.Iterator;
import java.util.Map;
import biomesoplenty.common.init.ModBiomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerLargeIsland extends BOPGenLayer
{
    public GenLayerLargeIsland(final long seed, final GenLayer parent) {
        super(seed);
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int outerWidth = areaWidth + 2;
        final int[] biomeIds = this.field_75909_a.func_75904_a(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int z = 0; z < areaHeight; ++z) {
            for (int x = 0; x < areaWidth; ++x) {
                final int biomeNorth = biomeIds[x + 1 + (z + 1 - 1) * (areaWidth + 2)];
                final int biomeEast = biomeIds[x + 1 + 1 + (z + 1) * (areaWidth + 2)];
                final int biomeWest = biomeIds[x + 1 - 1 + (z + 1) * (areaWidth + 2)];
                final int biomeSouth = biomeIds[x + 1 + (z + 1 + 1) * (areaWidth + 2)];
                final int centerVal = biomeIds[x + 1 + (z + 1) * outerWidth];
                this.func_75903_a((long)(x + areaX), (long)(z + areaY));
                if (centerVal == 0 && biomeNorth == 0 && biomeEast == 0 && biomeWest == 0 && biomeSouth == 0 && this.func_75902_a(50) == 0) {
                    out[x + z * areaWidth] = this.getRandomIslandBiome();
                }
                else {
                    out[x + z * areaWidth] = centerVal;
                }
            }
        }
        return out;
    }
    
    public int getRandomIslandBiome() {
        if (ModBiomes.totalIslandBiomesWeight <= 0) {
            return 0;
        }
        int weight = this.func_75902_a(ModBiomes.totalIslandBiomesWeight);
        final Iterator<Map.Entry<Integer, Integer>> iterator = ModBiomes.islandBiomesMap.entrySet().iterator();
        Map.Entry<Integer, Integer> item;
        do {
            item = iterator.next();
            weight -= item.getValue();
        } while (weight >= 0);
        return item.getKey();
    }
}
