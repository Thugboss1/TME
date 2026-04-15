// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome.layer;

import thecodex6824.thaumicaugmentation.api.world.TABiomes;
import net.minecraft.world.gen.layer.GenLayerVoronoiZoom;
import net.minecraft.world.gen.layer.GenLayerZoom;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.layer.GenLayer;

public class GenLayerEmptiness extends GenLayer
{
    protected static final Biome[] ALLOWED_BIOMES;
    
    public GenLayerEmptiness(final long seed) {
        super(seed);
    }
    
    public GenLayerEmptiness(final long seed, final GenLayer layer) {
        super(seed);
        this.field_75909_a = layer;
    }
    
    public int[] func_75904_a(final int areaX, final int areaZ, final int areaWidth, final int areaHeight) {
        final int[] ret = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int z = 0; z < areaHeight; ++z) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(areaX + x), (long)(areaZ + z));
                ret[x + z * areaWidth] = Biome.func_185362_a(GenLayerEmptiness.ALLOWED_BIOMES[this.func_75902_a(GenLayerEmptiness.ALLOWED_BIOMES.length)]);
            }
        }
        return ret;
    }
    
    public static GenLayer[] createLayers(final long seed) {
        GenLayer biome = new GenLayerEmptiness(14676L);
        biome = (GenLayer)new GenLayerZoom(10000L, biome);
        biome = (GenLayer)new GenLayerZoom(10001L, biome);
        biome = (GenLayer)new GenLayerZoom(10002L, biome);
        biome = (GenLayer)new GenLayerZoom(10003L, biome);
        biome = (GenLayer)new GenLayerZoom(10004L, biome);
        final GenLayer voronoiZoom = (GenLayer)new GenLayerVoronoiZoom(10L, biome);
        biome.func_75905_a(seed);
        voronoiZoom.func_75905_a(seed);
        return new GenLayer[] { biome, voronoiZoom };
    }
    
    static {
        ALLOWED_BIOMES = new Biome[] { TABiomes.EMPTINESS, TABiomes.TAINTED_LANDS, TABiomes.EMPTINESS_HIGHLANDS };
    }
}
