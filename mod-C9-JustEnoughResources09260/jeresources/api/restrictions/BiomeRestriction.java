// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.restrictions;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Iterator;
import net.minecraftforge.common.BiomeDictionary;
import jeresources.util.BiomeHelper;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraft.world.biome.Biome;
import java.util.List;

public class BiomeRestriction
{
    public static final BiomeRestriction NONE;
    public static final BiomeRestriction OCEAN;
    public static final BiomeRestriction PLAINS;
    public static final BiomeRestriction FOREST;
    public static final BiomeRestriction SANDY;
    public static final BiomeRestriction SNOWY;
    public static final BiomeRestriction HILLS;
    public static final BiomeRestriction MUSHROOM;
    public static final BiomeRestriction HOT;
    public static final BiomeRestriction COLD;
    public static final BiomeRestriction TEMPERATE;
    private static final int extremeHillsBiomeId = 3;
    private static final int extremeHillsEdgeBiomeId = 20;
    public static final BiomeRestriction EXTREME_HILLS;
    private List<Biome> biomes;
    private Type type;
    
    public BiomeRestriction() {
        this.biomes = new ArrayList<Biome>();
        this.type = Type.NONE;
    }
    
    public BiomeRestriction(final Biome biome) {
        this(Type.WHITELIST, biome);
    }
    
    public BiomeRestriction(final Type type, final Biome biome) {
        this(type, biome, new Biome[0]);
    }
    
    public BiomeRestriction(final Biome biome, final Biome... moreBiomes) {
        this(Type.WHITELIST, biome, moreBiomes);
    }
    
    public BiomeRestriction(final Type type, final Biome biome, final Biome... moreBiomes) {
        this.biomes = new ArrayList<Biome>();
        this.type = type;
        switch (type) {
            case NONE: {
                break;
            }
            case WHITELIST: {
                this.biomes.add(biome);
                this.biomes.addAll(Arrays.asList(moreBiomes));
                break;
            }
            default: {
                (this.biomes = BiomeHelper.getAllBiomes()).remove(biome);
                this.biomes.removeAll(Arrays.asList(moreBiomes));
                break;
            }
        }
    }
    
    public BiomeRestriction(final BiomeDictionary.Type type, final BiomeDictionary.Type... biomeTypes) {
        this(Type.WHITELIST, type, biomeTypes);
    }
    
    public BiomeRestriction(final Type type, final BiomeDictionary.Type biomeType, final BiomeDictionary.Type... biomeTypes) {
        this.biomes = new ArrayList<Biome>();
        this.type = type;
        switch (type) {
            case NONE: {
                break;
            }
            case WHITELIST: {
                this.biomes = this.getBiomes(biomeType, biomeTypes);
                break;
            }
            default: {
                (this.biomes = BiomeHelper.getAllBiomes()).removeAll(this.getBiomes(biomeType, biomeTypes));
                break;
            }
        }
    }
    
    private ArrayList<Biome> getBiomes(final BiomeDictionary.Type biomeType, final BiomeDictionary.Type... biomeTypes) {
        ArrayList<Biome> biomes = new ArrayList<Biome>();
        biomes.addAll(BiomeDictionary.getBiomes(biomeType));
        for (int i = 1; i < biomeTypes.length; ++i) {
            final ArrayList<Biome> newBiomes = new ArrayList<Biome>();
            for (final Biome biome : BiomeDictionary.getBiomes(biomeTypes[i])) {
                if (biomes.remove(biome)) {
                    newBiomes.add(biome);
                }
            }
            biomes = newBiomes;
        }
        return biomes;
    }
    
    public List<String> toStringList() {
        return this.biomes.stream().filter(biome -> !biome.func_185359_l().equals("")).map(biome -> "  " + biome.func_185359_l()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof BiomeRestriction) {
            final BiomeRestriction other = (BiomeRestriction)obj;
            return other.biomes.size() == this.biomes.size() && other.biomes.containsAll(this.biomes);
        }
        return false;
    }
    
    public boolean isMergeAble(final BiomeRestriction other) {
        return other.type == Type.NONE || (this.type != Type.NONE && !this.biomes.isEmpty() && other.biomes.containsAll(this.biomes));
    }
    
    @Override
    public String toString() {
        return "Biomes: " + this.type + ((this.type != Type.NONE) ? (" - " + this.biomes.size()) : "");
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode() ^ this.biomes.hashCode();
    }
    
    static {
        NONE = new BiomeRestriction();
        OCEAN = new BiomeRestriction(BiomeDictionary.Type.OCEAN, new BiomeDictionary.Type[0]);
        PLAINS = new BiomeRestriction(BiomeDictionary.Type.PLAINS, new BiomeDictionary.Type[0]);
        FOREST = new BiomeRestriction(BiomeDictionary.Type.FOREST, new BiomeDictionary.Type[0]);
        SANDY = new BiomeRestriction(BiomeDictionary.Type.FOREST, new BiomeDictionary.Type[0]);
        SNOWY = new BiomeRestriction(BiomeDictionary.Type.FOREST, new BiomeDictionary.Type[0]);
        HILLS = new BiomeRestriction(BiomeDictionary.Type.HILLS, new BiomeDictionary.Type[0]);
        MUSHROOM = new BiomeRestriction(BiomeDictionary.Type.MUSHROOM, new BiomeDictionary.Type[0]);
        HOT = new BiomeRestriction(BiomeDictionary.Type.HOT, new BiomeDictionary.Type[0]);
        COLD = new BiomeRestriction(BiomeDictionary.Type.COLD, new BiomeDictionary.Type[0]);
        TEMPERATE = new BiomeRestriction(Type.BLACKLIST, BiomeDictionary.Type.HOT, new BiomeDictionary.Type[] { BiomeDictionary.Type.COLD });
        EXTREME_HILLS = new BiomeRestriction(Type.WHITELIST, Biome.func_150568_d(3), new Biome[] { Biome.func_150568_d(20) });
    }
}
