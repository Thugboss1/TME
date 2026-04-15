// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerBiomeIslands extends BOPGenLayer
{
    private GenLayer climateLayer;
    private int islandChance;
    
    public GenLayerBiomeIslands(final long seed, final GenLayer biomesLayer, final GenLayer climateLayer, final int islandChance) {
        super(seed);
        this.field_75909_a = biomesLayer;
        this.climateLayer = climateLayer;
        this.islandChance = islandChance;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] biomeIds = this.field_75909_a.func_75904_a(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        final int[] climateVals = this.climateLayer.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int z = 0; z < areaHeight; ++z) {
            for (int x = 0; x < areaWidth; ++x) {
                final int biomeID = biomeIds[x + 1 + (z + 1) * (areaWidth + 2)];
                this.func_75903_a((long)(x + areaX), (long)(z + areaY));
                if ((biomeID == Biome.func_185362_a(Biomes.field_76771_b) || biomeID == Biome.func_185362_a(Biomes.field_150575_M)) && this.func_75902_a(this.islandChance) == 0) {
                    final int biomeNorth = biomeIds[x + 1 + (z + 1 - 1) * (areaWidth + 2)];
                    final int biomeEast = biomeIds[x + 1 + 1 + (z + 1) * (areaWidth + 2)];
                    final int biomeWest = biomeIds[x + 1 - 1 + (z + 1) * (areaWidth + 2)];
                    final int biomeSouth = biomeIds[x + 1 + (z + 1 + 1) * (areaWidth + 2)];
                    if ((biomeNorth == Biome.func_185362_a(Biomes.field_76771_b) || biomeNorth == Biome.func_185362_a(Biomes.field_150575_M)) && (biomeEast == Biome.func_185362_a(Biomes.field_76771_b) || biomeEast == Biome.func_185362_a(Biomes.field_150575_M)) && (biomeWest == Biome.func_185362_a(Biomes.field_76771_b) || biomeWest == Biome.func_185362_a(Biomes.field_150575_M)) && (biomeSouth == Biome.func_185362_a(Biomes.field_76771_b) || biomeSouth == Biome.func_185362_a(Biomes.field_150575_M))) {
                        final int climateVal = climateVals[x + z * areaWidth];
                        out[x + z * areaWidth] = Biome.func_185362_a(BOPClimates.lookup(climateVal).getRandomBiome(this));
                    }
                    else {
                        out[x + z * areaWidth] = biomeID;
                    }
                }
                else {
                    out[x + z * areaWidth] = biomeID;
                }
            }
        }
        return out;
    }
}
