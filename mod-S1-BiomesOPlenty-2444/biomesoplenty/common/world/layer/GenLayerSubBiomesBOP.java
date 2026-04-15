// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import biomesoplenty.common.init.ModBiomes;
import java.util.List;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerSubBiomesBOP extends BOPGenLayer
{
    private GenLayer subBiomesInit;
    
    public GenLayerSubBiomesBOP(final long seed, final GenLayer biomesLayer, final GenLayer subBiomesInit) {
        super(seed);
        this.field_75909_a = biomesLayer;
        this.subBiomesInit = subBiomesInit;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] biomeIds = this.field_75909_a.func_75904_a(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        final int[] initVals = this.subBiomesInit.func_75904_a(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int z = 0; z < areaHeight; ++z) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(x + areaX), (long)(z + areaY));
                final int biomeID = biomeIds[x + 1 + (z + 1) * (areaWidth + 2)];
                final int initVal = initVals[x + 1 + (z + 1) * (areaWidth + 2)] % 29;
                final boolean tryRareBiome = initVal == 1;
                final boolean tryRareHillsBiome = initVal == 2;
                if (biomeID != 0 && tryRareBiome) {
                    out[x + z * areaWidth] = this.getRareSubBiome(biomeID);
                }
                else if (this.func_75902_a(3) != 0 && !tryRareHillsBiome) {
                    out[x + z * areaWidth] = biomeID;
                }
                else {
                    int altBiomeID = this.getCommonSubBiome(biomeID);
                    if (altBiomeID == biomeID) {
                        out[x + z * areaWidth] = biomeID;
                    }
                    else {
                        if (tryRareHillsBiome) {
                            altBiomeID = this.getRareSubBiome(altBiomeID);
                        }
                        final int biomeNorth = biomeIds[x + 1 + (z + 1 - 1) * (areaWidth + 2)];
                        final int biomeEast = biomeIds[x + 1 + 1 + (z + 1) * (areaWidth + 2)];
                        final int biomeWest = biomeIds[x + 1 - 1 + (z + 1) * (areaWidth + 2)];
                        final int biomeSouth = biomeIds[x + 1 + (z + 1 + 1) * (areaWidth + 2)];
                        int surroundingSameCount = 0;
                        if (func_151616_a(biomeNorth, biomeID)) {
                            ++surroundingSameCount;
                        }
                        if (func_151616_a(biomeEast, biomeID)) {
                            ++surroundingSameCount;
                        }
                        if (func_151616_a(biomeWest, biomeID)) {
                            ++surroundingSameCount;
                        }
                        if (func_151616_a(biomeSouth, biomeID)) {
                            ++surroundingSameCount;
                        }
                        if (surroundingSameCount >= 3) {
                            out[x + z * areaWidth] = altBiomeID;
                        }
                        else {
                            out[x + z * areaWidth] = biomeID;
                        }
                    }
                }
            }
        }
        return out;
    }
    
    public int getRareSubBiome(final int biomeId) {
        final int subBiomeId = Biome.func_185362_a(Biome.func_185356_b(Biome.func_150568_d(biomeId)));
        return (subBiomeId == -1) ? biomeId : subBiomeId;
    }
    
    public int getCommonSubBiome(final int biomeId) {
        final List<Integer> subBiomeIds = ModBiomes.subBiomesMap.get(biomeId);
        if (subBiomeIds == null) {
            return biomeId;
        }
        final int n = subBiomeIds.size();
        return (n == 0) ? biomeId : ((n == 1) ? subBiomeIds.get(0) : ((int)subBiomeIds.get(this.func_75902_a(n))));
    }
}
