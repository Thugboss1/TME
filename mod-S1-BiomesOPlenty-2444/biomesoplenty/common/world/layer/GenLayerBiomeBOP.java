// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraftforge.common.BiomeManager;
import biomesoplenty.common.init.ModBiomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.common.world.BOPWorldSettings;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerBiomeBOP extends BOPGenLayer
{
    private BOPWorldSettings settings;
    private GenLayer landMassLayer;
    private GenLayerClimate climateLayer;
    
    public GenLayerBiomeBOP(final long seed, final GenLayer landMassLayer, final GenLayerClimate climateLayer, final BOPWorldSettings settings) {
        super(seed);
        this.landMassLayer = landMassLayer;
        this.climateLayer = climateLayer;
        this.settings = settings;
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] landSeaValues = this.landMassLayer.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] climateValues = this.climateLayer.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int x = 0; x < areaHeight; ++x) {
            for (int z = 0; z < areaWidth; ++z) {
                final int index = z + x * areaWidth;
                this.func_75903_a((long)(z + areaX), (long)(x + areaY));
                final int landSeaVal = landSeaValues[index];
                final int climateOrdinal = climateValues[index];
                BOPClimates climate;
                try {
                    climate = BOPClimates.lookup(climateOrdinal);
                }
                catch (final ArrayIndexOutOfBoundsException e) {
                    final String msg = "Climate lookup failed climateOrdinal: " + climateOrdinal + " climate layer mapping: " + this.climateLayer.debugClimateMappingInts();
                    throw new RuntimeException(msg, e);
                }
                if (landSeaVal == Biome.func_185362_a(Biomes.field_150575_M)) {
                    out[index] = Biome.func_185362_a(climate.getRandomOceanBiome(this, true));
                }
                else if ((landSeaVal == Biome.func_185362_a(Biomes.field_76789_p) || ModBiomes.islandBiomesMap.containsKey(landSeaVal)) && climate.biomeType != BiomeManager.BiomeType.ICY) {
                    out[index] = landSeaVal;
                }
                else if (landSeaVal == 0) {
                    out[index] = Biome.func_185362_a(climate.getRandomOceanBiome(this, false));
                }
                else {
                    out[index] = Biome.func_185362_a(climate.getRandomBiome(this));
                }
            }
        }
        return out;
    }
}
