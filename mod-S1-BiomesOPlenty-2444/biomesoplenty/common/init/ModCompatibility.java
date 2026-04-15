// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.biome.Biome;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.List;
import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.common.integration.ThaumcraftCompat;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.BiomeManager;
import com.google.common.base.Function;

public class ModCompatibility
{
    public static final Function<BiomeManager.BiomeEntry, WrappedBiomeEntry> WRAP_BIOME_ENTRIES;
    
    public static void postInit() {
        if (Loader.isModLoaded("Thaumcraft")) {
            try {
                ThaumcraftCompat.init();
            }
            catch (final Exception e) {
                BiomesOPlenty.logger.error("There was an error while integrating Thaumcraft with Biomes O' Plenty", (Throwable)e);
            }
        }
        copyModBiomeWeights();
    }
    
    private static void copyModBiomeWeights() {
        try {
            final List<BiomeManager.BiomeEntry>[] vanillaBiomes = (List<BiomeManager.BiomeEntry>[])ReflectionHelper.findMethod((Class)BiomeManager.class, "setupBiomes", "setupBiomes", new Class[0]).invoke(null, new Object[0]);
            for (final BiomeManager.BiomeType type : BiomeManager.BiomeType.values()) {
                final List<WrappedBiomeEntry> entries = Lists.transform((List)Lists.newArrayList((Iterable)BiomeManager.getBiomes(type)), (Function)ModCompatibility.WRAP_BIOME_ENTRIES);
                final List<WrappedBiomeEntry> vanillaEntries = (type.ordinal() < vanillaBiomes.length) ? Lists.transform((List)vanillaBiomes[type.ordinal()], (Function)ModCompatibility.WRAP_BIOME_ENTRIES) : Lists.newArrayList();
                entries.removeAll(vanillaEntries);
                for (final WrappedBiomeEntry wrappedEntry : entries) {
                    remapBiomeToBoP(wrappedEntry.biomeEntry.biome, type, wrappedEntry.biomeEntry.field_76292_a);
                }
            }
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("An error has occurred whilst copying mod biomes");
            e.printStackTrace();
        }
    }
    
    private static void remapBiomeToBoP(final Biome biome, final BiomeManager.BiomeType type, final int weight) {
        for (final BOPClimates climate : BOPClimates.values()) {
            if (climate.biomeType == type) {
                climate.addBiome(weight, biome);
            }
        }
    }
    
    static {
        WRAP_BIOME_ENTRIES = (Function)new Function<BiomeManager.BiomeEntry, WrappedBiomeEntry>() {
            public WrappedBiomeEntry apply(final BiomeManager.BiomeEntry input) {
                return new WrappedBiomeEntry(input);
            }
        };
    }
    
    private static class WrappedBiomeEntry
    {
        private BiomeManager.BiomeEntry biomeEntry;
        
        private WrappedBiomeEntry(final BiomeManager.BiomeEntry biomeEntry) {
            this.biomeEntry = biomeEntry;
        }
        
        @Override
        public boolean equals(final Object input) {
            if (input == null) {
                return false;
            }
            if (input == this) {
                return true;
            }
            if (!(input instanceof WrappedBiomeEntry)) {
                return false;
            }
            final WrappedBiomeEntry other = (WrappedBiomeEntry)input;
            return other.biomeEntry.field_76292_a == this.biomeEntry.field_76292_a && other.biomeEntry.biome == this.biomeEntry.biome;
        }
    }
}
