// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.biome.BiomeMesa;
import biomesoplenty.api.biome.IExtendedBiome;
import biomesoplenty.common.util.biome.BiomeUtils;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraft.world.biome.BiomeJungle;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import com.google.common.base.Predicate;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerShoreBOP extends BOPGenLayer
{
    private static final Predicate<Integer> OCEAN_PREDICATE;
    private static final Predicate<Integer> OCEANIC_PREDICATE;
    private static final Predicate<Integer> JUNGLE_BORDER_PREDICATE;
    private static final Predicate<Integer> MESA_PREDICATE;
    
    public GenLayerShoreBOP(final long seed, final GenLayer parent) {
        super(seed);
        this.field_75909_a = parent;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] biomeIds = this.field_75909_a.func_75904_a(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int z = 0; z < areaHeight; ++z) {
            for (int x = 0; x < areaWidth; ++x) {
                this.func_75903_a((long)(x + areaX), (long)(z + areaY));
                final int biomeId = biomeIds[x + 1 + (z + 1) * (areaWidth + 2)];
                final Biome biome = Biome.func_150568_d(biomeId);
                if (biomeId == Biome.func_185362_a(Biomes.field_76789_p)) {
                    this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_76788_q), GenLayerShoreBOP.OCEAN_PREDICATE);
                }
                else if (biome != null && biome.func_150562_l() == BiomeJungle.class) {
                    final int biomeNorth = biomeIds[x + 1 + (z + 1 - 1) * (areaWidth + 2)];
                    final int biomeEast = biomeIds[x + 1 + 1 + (z + 1) * (areaWidth + 2)];
                    final int biomeWest = biomeIds[x + 1 - 1 + (z + 1) * (areaWidth + 2)];
                    final int biomeSouth = biomeIds[x + 1 + (z + 1 + 1) * (areaWidth + 2)];
                    if (GenLayerShoreBOP.JUNGLE_BORDER_PREDICATE.apply((Object)biomeNorth) && GenLayerShoreBOP.JUNGLE_BORDER_PREDICATE.apply((Object)biomeEast) && GenLayerShoreBOP.JUNGLE_BORDER_PREDICATE.apply((Object)biomeWest) && GenLayerShoreBOP.JUNGLE_BORDER_PREDICATE.apply((Object)biomeSouth)) {
                        this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_76787_r), GenLayerShoreBOP.OCEANIC_PREDICATE);
                    }
                    else {
                        out[x + z * areaWidth] = Biome.func_185362_a(Biomes.field_150574_L);
                    }
                }
                else if (biomeId != Biome.func_185362_a(Biomes.field_76770_e) && biomeId != Biome.func_185362_a(Biomes.field_150580_W) && biomeId != Biome.func_185362_a(Biomes.field_76783_v)) {
                    if (biome != null && biome.func_150559_j()) {
                        if (func_151618_b(biomeId)) {
                            out[x + z * areaWidth] = biomeId;
                        }
                        else {
                            Biome beachBiome = null;
                            if (BOPBiomes.REG_INSTANCE.getExtendedBiome(biome) != null) {
                                final IExtendedBiome extBiome = BOPBiomes.REG_INSTANCE.getExtendedBiome(biome);
                                beachBiome = BiomeUtils.getBiomeForLoc(extBiome.getBeachLocation());
                            }
                            this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, (beachBiome == null) ? biomeId : Biome.func_185362_a(Biomes.field_150577_O), GenLayerShoreBOP.OCEANIC_PREDICATE);
                        }
                    }
                    else if (biomeId != Biome.func_185362_a(Biomes.field_150589_Z) && biomeId != Biome.func_185362_a(Biomes.field_150607_aa)) {
                        if (biomeId != Biome.func_185362_a(Biomes.field_76771_b) && biomeId != Biome.func_185362_a(Biomes.field_150575_M) && biomeId != Biome.func_185362_a(Biomes.field_76781_i) && biomeId != Biome.func_185362_a(Biomes.field_76780_h)) {
                            if (biome != null && BOPBiomes.REG_INSTANCE.getExtendedBiome(biome) != null) {
                                final IExtendedBiome extBiome2 = BOPBiomes.REG_INSTANCE.getExtendedBiome(biome);
                                final Biome beachBiome2 = BiomeUtils.getBiomeForLoc(extBiome2.getBeachLocation());
                                this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, (beachBiome2 == null) ? biomeId : Biome.func_185362_a(beachBiome2), GenLayerShoreBOP.OCEANIC_PREDICATE);
                            }
                            else {
                                this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_76787_r), GenLayerShoreBOP.OCEANIC_PREDICATE);
                            }
                        }
                        else {
                            out[x + z * areaWidth] = biomeId;
                        }
                    }
                    else {
                        final int biomeNorth = biomeIds[x + 1 + (z + 1 - 1) * (areaWidth + 2)];
                        final int biomeEast = biomeIds[x + 1 + 1 + (z + 1) * (areaWidth + 2)];
                        final int biomeWest = biomeIds[x + 1 - 1 + (z + 1) * (areaWidth + 2)];
                        final int biomeSouth = biomeIds[x + 1 + (z + 1 + 1) * (areaWidth + 2)];
                        if (!func_151618_b(biomeNorth) && !func_151618_b(biomeEast) && !func_151618_b(biomeWest) && !func_151618_b(biomeSouth)) {
                            this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_76769_d), GenLayerShoreBOP.MESA_PREDICATE);
                        }
                        else {
                            out[x + z * areaWidth] = biomeId;
                        }
                    }
                }
                else {
                    this.setBiomeWithAdjacent(biomeIds, out, x, z, areaWidth, biomeId, Biome.func_185362_a(Biomes.field_150576_N), GenLayerShoreBOP.OCEANIC_PREDICATE);
                }
            }
        }
        return out;
    }
    
    private void setBiomeWithAdjacent(final int[] biomeIds, final int[] out, final int x, final int z, final int areaWidth, final int biomeId, final int beachId, final Predicate<Integer> adjacentPredicate) {
        final int biomeNorth = biomeIds[x + 1 + (z + 1 - 1) * (areaWidth + 2)];
        final int biomeEast = biomeIds[x + 1 + 1 + (z + 1) * (areaWidth + 2)];
        final int biomeWest = biomeIds[x + 1 - 1 + (z + 1) * (areaWidth + 2)];
        final int biomeSouth = biomeIds[x + 1 + (z + 1 + 1) * (areaWidth + 2)];
        if (adjacentPredicate.apply((Object)biomeNorth) || adjacentPredicate.apply((Object)biomeEast) || adjacentPredicate.apply((Object)biomeWest) || adjacentPredicate.apply((Object)biomeSouth)) {
            out[x + z * areaWidth] = beachId;
        }
        else {
            out[x + z * areaWidth] = biomeId;
        }
    }
    
    static /* synthetic */ boolean access$000(final int x0) {
        return func_151618_b(x0);
    }
    
    static /* synthetic */ boolean access$100(final int x0) {
        return func_151618_b(x0);
    }
    
    static {
        OCEAN_PREDICATE = (Predicate)new Predicate<Integer>() {
            public boolean apply(final Integer input) {
                return input == Biome.func_185362_a(Biomes.field_76771_b);
            }
        };
        OCEANIC_PREDICATE = (Predicate)new Predicate<Integer>() {
            public boolean apply(final Integer input) {
                return GenLayerShoreBOP.access$000(input);
            }
        };
        JUNGLE_BORDER_PREDICATE = (Predicate)new Predicate<Integer>() {
            public boolean apply(final Integer input) {
                return (Biome.func_150568_d((int)input) != null && Biome.func_150568_d((int)input).func_150562_l() == BiomeJungle.class) || input == Biome.func_185362_a(Biomes.field_150574_L) || input == Biome.func_185362_a(Biomes.field_76782_w) || input == Biome.func_185362_a(Biomes.field_76792_x) || input == Biome.func_185362_a(Biomes.field_76767_f) || input == Biome.func_185362_a(Biomes.field_76768_g) || GenLayerShoreBOP.access$100(input);
            }
        };
        MESA_PREDICATE = (Predicate)new Predicate<Integer>() {
            public boolean apply(final Integer input) {
                return !(Biome.func_150568_d((int)input) instanceof BiomeMesa);
            }
        };
    }
}
