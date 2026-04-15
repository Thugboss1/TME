// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world;

import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeProvider;
import java.util.Set;
import net.minecraft.world.World;
import java.util.HashMap;

public final class WorldDataCache
{
    private static boolean init;
    private static final HashMap<Integer, WorldData> PROVIDERS;
    
    private WorldDataCache() {
    }
    
    public static void addOrUpdateData(final World world) {
        WorldDataCache.PROVIDERS.put(world.field_73011_w.getDimension(), new WorldData(world.field_73011_w));
    }
    
    public static WorldData getData(final int dim) {
        return WorldDataCache.PROVIDERS.get(dim);
    }
    
    public static Set<Integer> listAllDimensions() {
        return WorldDataCache.PROVIDERS.keySet();
    }
    
    public static void setInitialized() {
        WorldDataCache.init = true;
    }
    
    public static boolean isInitialized() {
        return WorldDataCache.init;
    }
    
    static {
        WorldDataCache.init = false;
        PROVIDERS = new HashMap<Integer, WorldData>();
    }
    
    public static class WorldData
    {
        private int id;
        private long seed;
        private BiomeProvider biome;
        private double factor;
        
        public WorldData(final WorldProvider provider) {
            this(provider.getDimension(), provider.getSeed(), provider.func_177499_m(), provider.getMovementFactor());
        }
        
        public WorldData(final int dimID, final long worldSeed, final BiomeProvider biomeProvider, final double moveFactor) {
            this.id = dimID;
            this.seed = worldSeed;
            this.biome = biomeProvider;
            this.factor = moveFactor;
        }
        
        public int getDimensionID() {
            return this.id;
        }
        
        public long getWorldSeed() {
            return this.seed;
        }
        
        public BiomeProvider getBiomeProvider() {
            return this.biome;
        }
        
        public double getMovementFactor() {
            return this.factor;
        }
    }
}
