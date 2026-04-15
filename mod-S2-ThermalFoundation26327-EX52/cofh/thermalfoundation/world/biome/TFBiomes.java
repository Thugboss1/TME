// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.world.biome;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.biome.Biome;
import java.util.ArrayList;

public class TFBiomes
{
    public static final TFBiomes INSTANCE;
    private static ArrayList<WrappedBiomeEntry> biomeList;
    public static BiomeFluxed biomeFluxed;
    
    private TFBiomes() {
    }
    
    public static void preInit() {
        TFBiomes.biomeFluxed = new BiomeFluxed(new Biome.BiomeProperties("Fluxed").func_185410_a(0.8f).func_185395_b(0.7f).func_185398_c(0.1f).func_185400_d(0.0f));
        MinecraftForge.EVENT_BUS.register((Object)TFBiomes.INSTANCE);
    }
    
    public static void postInit() {
        for (final WrappedBiomeEntry wrapped : TFBiomes.biomeList) {
            wrapped.initialize();
        }
    }
    
    @SubscribeEvent
    public void registerBiomes(final RegistryEvent.Register<Biome> event) {
        final IForgeRegistry<Biome> registry = (IForgeRegistry<Biome>)event.getRegistry();
        register(registry, TFBiomes.biomeFluxed, "meadow", BiomeManager.BiomeType.COOL, 7000000, true, true, true, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET);
    }
    
    public static void register(final IForgeRegistry<Biome> registry, final Biome biome, final String name, final BiomeManager.BiomeType type, final int weight, final boolean enable, final boolean spawn, final boolean village, final BiomeDictionary.Type... biomeDictTypes) {
        if (!enable) {
            return;
        }
        biome.setRegistryName(name);
        registry.register((IForgeRegistryEntry)biome);
        for (final BiomeDictionary.Type biomeDictType : biomeDictTypes) {
            BiomeDictionary.addTypes(biome, new BiomeDictionary.Type[] { biomeDictType });
        }
        TFBiomes.biomeList.add(new WrappedBiomeEntry(biome, type, weight, spawn, village));
    }
    
    static {
        INSTANCE = new TFBiomes();
        TFBiomes.biomeList = new ArrayList<WrappedBiomeEntry>();
    }
    
    public static class WrappedBiomeEntry
    {
        public final Biome biome;
        public final BiomeManager.BiomeType type;
        public final boolean spawn;
        public final boolean village;
        public final BiomeManager.BiomeEntry entry;
        
        public WrappedBiomeEntry(final Biome biome, final BiomeManager.BiomeType type, final int weight, final boolean spawn, final boolean village) {
            this.biome = biome;
            this.type = type;
            this.spawn = spawn;
            this.village = village;
            this.entry = new BiomeManager.BiomeEntry(biome, weight);
        }
        
        public void initialize() {
            BiomeManager.addBiome(this.type, this.entry);
            if (this.village) {
                BiomeManager.addVillageBiome(this.biome, true);
            }
            if (this.spawn) {
                BiomeManager.addSpawnBiome(this.biome);
            }
        }
    }
}
