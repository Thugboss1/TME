// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.biome.Biome;
import com.google.common.base.Optional;
import net.minecraft.init.Biomes;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerBiomeEdgeBOP extends BOPGenLayer
{
    public GenLayerBiomeEdgeBOP(final long seed, final GenLayer parent) {
        super(seed);
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] parentVals = this.field_75909_a.func_75904_a(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int y = 0; y < areaHeight; ++y) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(x + areaX), (long)(y + areaY));
                final int biomeId = parentVals[x + 1 + (y + 1) * (areaWidth + 2)];
                if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, BOPBiomes.mountain, BOPBiomes.mountain_foothills)) {
                    if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, BOPBiomes.alps, BOPBiomes.alps_foothills)) {
                        if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, BOPBiomes.redwood_forest, BOPBiomes.redwood_forest_edge)) {
                            if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, BOPBiomes.wasteland, (Optional<Biome>)Optional.of((Object)Biomes.field_76769_d))) {
                                if (!this.replaceBiomeEdgeIfNecessary(parentVals, out, x, y, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_76770_e), Biome.func_185362_a(Biomes.field_76783_v))) {
                                    if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_150607_aa), Biome.func_185362_a(Biomes.field_150589_Z))) {
                                        if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_150608_ab), Biome.func_185362_a(Biomes.field_150589_Z))) {
                                            if (!this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_150578_U), Biome.func_185362_a(Biomes.field_76768_g))) {
                                                if (biomeId == Biome.func_185362_a(Biomes.field_76769_d)) {
                                                    final int northBiomeId = parentVals[x + 1 + (y + 1 - 1) * (areaWidth + 2)];
                                                    final int eastBiomeId = parentVals[x + 1 + 1 + (y + 1) * (areaWidth + 2)];
                                                    final int westBiomeId = parentVals[x + 1 - 1 + (y + 1) * (areaWidth + 2)];
                                                    final int southBiomeId = parentVals[x + 1 + (y + 1 + 1) * (areaWidth + 2)];
                                                    if (northBiomeId != Biome.func_185362_a(Biomes.field_76774_n) && eastBiomeId != Biome.func_185362_a(Biomes.field_76774_n) && westBiomeId != Biome.func_185362_a(Biomes.field_76774_n) && southBiomeId != Biome.func_185362_a(Biomes.field_76774_n)) {
                                                        out[x + y * areaWidth] = biomeId;
                                                    }
                                                    else {
                                                        out[x + y * areaWidth] = Biome.func_185362_a(Biomes.field_150580_W);
                                                    }
                                                }
                                                else if (biomeId == Biome.func_185362_a(Biomes.field_76780_h)) {
                                                    final int northBiomeId = parentVals[x + 1 + (y + 1 - 1) * (areaWidth + 2)];
                                                    final int eastBiomeId = parentVals[x + 1 + 1 + (y + 1) * (areaWidth + 2)];
                                                    final int westBiomeId = parentVals[x + 1 - 1 + (y + 1) * (areaWidth + 2)];
                                                    final int southBiomeId = parentVals[x + 1 + (y + 1 + 1) * (areaWidth + 2)];
                                                    if (northBiomeId != Biome.func_185362_a(Biomes.field_76769_d) && eastBiomeId != Biome.func_185362_a(Biomes.field_76769_d) && westBiomeId != Biome.func_185362_a(Biomes.field_76769_d) && southBiomeId != Biome.func_185362_a(Biomes.field_76769_d) && northBiomeId != Biome.func_185362_a(Biomes.field_150584_S) && eastBiomeId != Biome.func_185362_a(Biomes.field_150584_S) && westBiomeId != Biome.func_185362_a(Biomes.field_150584_S) && southBiomeId != Biome.func_185362_a(Biomes.field_150584_S) && northBiomeId != Biome.func_185362_a(Biomes.field_76774_n) && eastBiomeId != Biome.func_185362_a(Biomes.field_76774_n) && westBiomeId != Biome.func_185362_a(Biomes.field_76774_n) && southBiomeId != Biome.func_185362_a(Biomes.field_76774_n)) {
                                                        if (northBiomeId != Biome.func_185362_a(Biomes.field_76782_w) && southBiomeId != Biome.func_185362_a(Biomes.field_76782_w) && eastBiomeId != Biome.func_185362_a(Biomes.field_76782_w) && westBiomeId != Biome.func_185362_a(Biomes.field_76782_w)) {
                                                            out[x + y * areaWidth] = biomeId;
                                                        }
                                                        else {
                                                            out[x + y * areaWidth] = Biome.func_185362_a(Biomes.field_150574_L);
                                                        }
                                                    }
                                                    else {
                                                        out[x + y * areaWidth] = Biome.func_185362_a(Biomes.field_76772_c);
                                                    }
                                                }
                                                else {
                                                    out[x + y * areaWidth] = biomeId;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return out;
    }
    
    private boolean replaceBiomeEdgeIfNecessary(final int[] parentVals, final int[] out, final int x, final int y, final int areaWidth, final int biomeId, final int fromBiomeId, final int toBiomeId) {
        if (!func_151616_a(biomeId, fromBiomeId)) {
            return false;
        }
        final int northBiomeId = parentVals[x + 1 + (y + 1 - 1) * (areaWidth + 2)];
        final int eastBiomeId = parentVals[x + 1 + 1 + (y + 1) * (areaWidth + 2)];
        final int westBiomeId = parentVals[x + 1 - 1 + (y + 1) * (areaWidth + 2)];
        final int southBiomeId = parentVals[x + 1 + (y + 1 + 1) * (areaWidth + 2)];
        if (this.canBiomesBeNeighbors(northBiomeId, fromBiomeId) && this.canBiomesBeNeighbors(eastBiomeId, fromBiomeId) && this.canBiomesBeNeighbors(westBiomeId, fromBiomeId) && this.canBiomesBeNeighbors(southBiomeId, fromBiomeId)) {
            out[x + y * areaWidth] = biomeId;
        }
        else {
            out[x + y * areaWidth] = toBiomeId;
        }
        return true;
    }
    
    private boolean replaceBiomeEdge(final int[] parentVals, final int[] out, final int x, final int y, final int areaWidth, final int biomeId, final Optional<Biome> fromBiome, final Optional<Biome> toBiome) {
        return fromBiome.isPresent() && toBiome.isPresent() && this.replaceBiomeEdge(parentVals, out, x, y, areaWidth, biomeId, Biome.func_185362_a((Biome)fromBiome.get()), Biome.func_185362_a((Biome)toBiome.get()));
    }
    
    private boolean replaceBiomeEdge(final int[] parentVals, final int[] out, final int x, final int y, final int areaWidth, final int biomeId, final int fromBiomeId, final int toBiomeId) {
        if (biomeId != fromBiomeId) {
            return false;
        }
        final int northBiomeId = parentVals[x + 1 + (y + 1 - 1) * (areaWidth + 2)];
        final int eastBiomeId = parentVals[x + 1 + 1 + (y + 1) * (areaWidth + 2)];
        final int westBiomeId = parentVals[x + 1 - 1 + (y + 1) * (areaWidth + 2)];
        final int southBiomeId = parentVals[x + 1 + (y + 1 + 1) * (areaWidth + 2)];
        if (func_151616_a(northBiomeId, fromBiomeId) && func_151616_a(eastBiomeId, fromBiomeId) && func_151616_a(westBiomeId, fromBiomeId) && func_151616_a(southBiomeId, fromBiomeId)) {
            out[x + y * areaWidth] = biomeId;
        }
        else {
            out[x + y * areaWidth] = toBiomeId;
        }
        return true;
    }
    
    private boolean canBiomesBeNeighbors(final int biomeA, final int biomeB) {
        if (func_151616_a(biomeA, biomeB)) {
            return true;
        }
        final Biome BiomeA = Biome.func_150568_d(biomeA);
        final Biome BiomeB = Biome.func_150568_d(biomeB);
        if (BiomeA != null && BiomeB != null) {
            final Biome.TempCategory tempcategory = BiomeA.func_150561_m();
            final Biome.TempCategory tempcategory2 = BiomeB.func_150561_m();
            return tempcategory == tempcategory2 || tempcategory == Biome.TempCategory.MEDIUM || tempcategory2 == Biome.TempCategory.MEDIUM;
        }
        return false;
    }
}
