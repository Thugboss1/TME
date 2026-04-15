// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.enums;

import net.minecraft.init.Biomes;
import java.util.Iterator;
import biomesoplenty.api.generation.BOPGenLayer;
import net.minecraft.world.biome.Biome;
import java.util.ArrayList;
import net.minecraftforge.common.BiomeManager;

public enum BOPClimates
{
    ICE_CAP(BiomeManager.BiomeType.ICY), 
    TUNDRA(BiomeManager.BiomeType.ICY), 
    BOREAL(BiomeManager.BiomeType.COOL), 
    COLD_SWAMP(BiomeManager.BiomeType.COOL), 
    WET_TEMPERATE(BiomeManager.BiomeType.WARM), 
    DRY_TEMPERATE(BiomeManager.BiomeType.WARM), 
    COOL_TEMPERATE(BiomeManager.BiomeType.COOL), 
    WARM_TEMPERATE(BiomeManager.BiomeType.WARM), 
    HOT_SWAMP(BiomeManager.BiomeType.WARM), 
    TROPICAL(BiomeManager.BiomeType.DESERT), 
    MEDITERANEAN(BiomeManager.BiomeType.WARM), 
    SAVANNA(BiomeManager.BiomeType.DESERT), 
    HOT_DESERT(BiomeManager.BiomeType.DESERT), 
    WASTELAND(BiomeManager.BiomeType.DESERT), 
    HELL((BiomeManager.BiomeType)null);
    
    public final BiomeManager.BiomeType biomeType;
    private int totalBiomesWeight;
    private ArrayList<WeightedBiomeEntry> landBiomes;
    private static BOPClimates[] values;
    private static final BOPClimates[] climateMapping;
    
    private BOPClimates(final BiomeManager.BiomeType biomeType) {
        this.landBiomes = new ArrayList<WeightedBiomeEntry>();
        this.biomeType = biomeType;
    }
    
    public BOPClimates addBiome(final int weight, final Biome biome) {
        return this.addBiome(new WeightedBiomeEntry(weight, biome));
    }
    
    public BOPClimates addBiome(final WeightedBiomeEntry biomeEntry) {
        this.totalBiomesWeight += biomeEntry.weight;
        this.landBiomes.add(biomeEntry);
        return this;
    }
    
    public Biome getRandomBiome(final BOPGenLayer layer) {
        int weight = layer.func_75902_a(this.totalBiomesWeight);
        final Iterator<WeightedBiomeEntry> iterator = this.landBiomes.iterator();
        WeightedBiomeEntry item;
        do {
            item = iterator.next();
            weight -= item.weight;
        } while (weight >= 0);
        return item.biome;
    }
    
    public Biome getRandomOceanBiome(final BOPGenLayer layer, final boolean deep) {
        return deep ? Biomes.field_150575_M : Biomes.field_76771_b;
    }
    
    public static BOPClimates lookup(final int i) {
        return BOPClimates.values[i];
    }
    
    public static int[] getClimateMappingInts() {
        final int[] out = new int[108];
        for (int i = 0; i < 108; ++i) {
            out[i] = BOPClimates.climateMapping[i].ordinal();
        }
        return out;
    }
    
    public static void printWeights() {
        for (final BOPClimates climate : values()) {
            for (final WeightedBiomeEntry entry : climate.landBiomes) {
                System.out.println(climate.name() + " " + entry.biome.func_185359_l() + " " + entry.weight);
            }
        }
    }
    
    static {
        BOPClimates.ICE_CAP.addBiome(10, Biomes.field_76774_n);
        BOPClimates.TUNDRA.addBiome(10, Biomes.field_150584_S).addBiome(10, Biomes.field_76770_e);
        BOPClimates.BOREAL.addBiome(5, Biomes.field_150578_U).addBiome(5, Biomes.field_76770_e).addBiome(20, Biomes.field_76768_g);
        BOPClimates.COLD_SWAMP.addBiome(5, Biomes.field_76780_h);
        BOPClimates.WET_TEMPERATE.addBiome(20, Biomes.field_150585_R).addBiome(5, Biomes.field_76767_f);
        BOPClimates.DRY_TEMPERATE.addBiome(5, Biomes.field_76772_c);
        BOPClimates.COOL_TEMPERATE.addBiome(15, Biomes.field_76767_f).addBiome(10, Biomes.field_150583_P);
        BOPClimates.WARM_TEMPERATE.addBiome(20, Biomes.field_76772_c).addBiome(5, Biomes.field_150583_P);
        BOPClimates.HOT_SWAMP.addBiome(5, Biomes.field_76780_h);
        BOPClimates.TROPICAL.addBiome(15, Biomes.field_76782_w);
        BOPClimates.MEDITERANEAN.addBiome(5, Biomes.field_76772_c);
        BOPClimates.SAVANNA.addBiome(20, Biomes.field_150588_X);
        BOPClimates.HOT_DESERT.addBiome(30, Biomes.field_76769_d).addBiome(15, Biomes.field_150608_ab);
        BOPClimates.WASTELAND.addBiome(1, Biomes.field_76769_d);
        BOPClimates.HELL.addBiome(30, Biomes.field_76778_j);
        BOPClimates.values = values();
        climateMapping = new BOPClimates[] { BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.ICE_CAP, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.TUNDRA, BOPClimates.COLD_SWAMP, BOPClimates.COLD_SWAMP, BOPClimates.COLD_SWAMP, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.BOREAL, BOPClimates.COLD_SWAMP, BOPClimates.COLD_SWAMP, BOPClimates.COLD_SWAMP, BOPClimates.WET_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.COLD_SWAMP, BOPClimates.WET_TEMPERATE, BOPClimates.WET_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.COOL_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.WET_TEMPERATE, BOPClimates.WET_TEMPERATE, BOPClimates.WET_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.DRY_TEMPERATE, BOPClimates.SAVANNA, BOPClimates.SAVANNA, BOPClimates.HOT_SWAMP, BOPClimates.HOT_SWAMP, BOPClimates.HOT_SWAMP, BOPClimates.WET_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.MEDITERANEAN, BOPClimates.MEDITERANEAN, BOPClimates.SAVANNA, BOPClimates.HOT_DESERT, BOPClimates.HOT_DESERT, BOPClimates.TROPICAL, BOPClimates.TROPICAL, BOPClimates.HOT_SWAMP, BOPClimates.HOT_SWAMP, BOPClimates.WET_TEMPERATE, BOPClimates.WARM_TEMPERATE, BOPClimates.MEDITERANEAN, BOPClimates.MEDITERANEAN, BOPClimates.SAVANNA, BOPClimates.HOT_DESERT, BOPClimates.HOT_DESERT, BOPClimates.WASTELAND, BOPClimates.TROPICAL, BOPClimates.TROPICAL, BOPClimates.TROPICAL, BOPClimates.HOT_SWAMP, BOPClimates.HOT_SWAMP, BOPClimates.MEDITERANEAN, BOPClimates.MEDITERANEAN, BOPClimates.SAVANNA, BOPClimates.HOT_DESERT, BOPClimates.HOT_DESERT, BOPClimates.WASTELAND, BOPClimates.WASTELAND };
    }
    
    public static class WeightedBiomeEntry
    {
        public final int weight;
        public final Biome biome;
        
        public WeightedBiomeEntry(final int weight, final Biome biome) {
            this.weight = weight;
            this.biome = biome;
        }
    }
}
