// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import biomesoplenty.common.biome.overworld.BOPOverworldBiome;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerRiverMixBOP extends BOPGenLayer
{
    private GenLayer biomesBranch;
    private GenLayer riversBranch;
    
    public GenLayerRiverMixBOP(final long seed, final GenLayer biomesBranch, final GenLayer riversBranch) {
        super(seed);
        this.biomesBranch = biomesBranch;
        this.riversBranch = riversBranch;
    }
    
    public void func_75905_a(final long worldSeed) {
        this.biomesBranch.func_75905_a(worldSeed);
        this.riversBranch.func_75905_a(worldSeed);
        super.func_75905_a(worldSeed);
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] biomeIds = this.biomesBranch.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] riverValues = this.riversBranch.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int i = 0; i < areaWidth * areaHeight; ++i) {
            if (biomeIds[i] != Biome.func_185362_a(Biomes.field_76776_l) && biomeIds[i] != Biome.func_185362_a(Biomes.field_76771_b) && biomeIds[i] != Biome.func_185362_a(Biomes.field_150575_M) && this.biomeSupportsRivers(biomeIds[i])) {
                if (riverValues[i] == Biome.func_185362_a(Biomes.field_76781_i)) {
                    if (biomeIds[i] == Biome.func_185362_a(Biomes.field_76774_n) || (BOPBiomes.snowy_forest.isPresent() && biomeIds[i] == Biome.func_185362_a((Biome)BOPBiomes.snowy_forest.get())) || (BOPBiomes.alps.isPresent() && biomeIds[i] == Biome.func_185362_a((Biome)BOPBiomes.alps.get()))) {
                        out[i] = Biome.func_185362_a(Biomes.field_76777_m);
                    }
                    else if (biomeIds[i] != Biome.func_185362_a(Biomes.field_76789_p) && biomeIds[i] != Biome.func_185362_a(Biomes.field_76788_q)) {
                        out[i] = (riverValues[i] & 0xFF);
                    }
                    else {
                        out[i] = Biome.func_185362_a(Biomes.field_76788_q);
                    }
                }
                else {
                    out[i] = biomeIds[i];
                }
            }
            else {
                out[i] = biomeIds[i];
            }
        }
        return out;
    }
    
    private boolean biomeSupportsRivers(final int biomeId) {
        final Biome biome = Biome.func_150568_d(biomeId);
        if (biome != null && biome instanceof BOPOverworldBiome) {
            final BOPOverworldBiome bopBiome = (BOPOverworldBiome)biome;
            return bopBiome.canGenerateRivers;
        }
        return true;
    }
}
