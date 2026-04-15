// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.biome.Biome;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.gen.layer.IntCache;
import biomesoplenty.common.world.BOPWorldSettings;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerBiomeBOPHell extends BOPGenLayer
{
    private BOPWorldSettings settings;
    
    public GenLayerBiomeBOPHell(final long seed, final BOPWorldSettings settings) {
        super(seed);
        this.settings = settings;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int x = 0; x < areaHeight; ++x) {
            for (int z = 0; z < areaWidth; ++z) {
                final int index = z + x * areaWidth;
                this.func_75903_a((long)(z + areaX), (long)(x + areaY));
                out[index] = Biome.func_185362_a(BOPClimates.HELL.getRandomBiome(this));
            }
        }
        return out;
    }
}
