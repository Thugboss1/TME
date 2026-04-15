// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world;

import net.minecraft.world.biome.Biome;
import java.util.HashMap;

public final class BiomeMonitorColors
{
    private static final MonitorColors NULL_ENTRY;
    private static HashMap<String, MonitorColors> overrides;
    
    private BiomeMonitorColors() {
    }
    
    public static void registerMonitorColorOverride(final Biome biome, final int grassColor, final int plantColor, final int waterColor) {
        BiomeMonitorColors.overrides.put(biome.getRegistryName().toString(), new MonitorColors(grassColor, plantColor, waterColor));
    }
    
    public static MonitorColors getMonitorColors(final Biome biome) {
        return BiomeMonitorColors.overrides.getOrDefault(biome.getRegistryName().toString(), BiomeMonitorColors.NULL_ENTRY);
    }
    
    public static void init() {
    }
    
    static {
        NULL_ENTRY = new MonitorColors(-1, -1, -1);
        BiomeMonitorColors.overrides = new HashMap<String, MonitorColors>();
    }
    
    public static class MonitorColors
    {
        private int grass;
        private int plants;
        private int water;
        
        public MonitorColors(final int g, final int p, final int w) {
            this.grass = g;
            this.plants = p;
            this.water = w;
        }
        
        public int getGrassColor() {
            return this.grass;
        }
        
        public int getPlantColor() {
            return this.plants;
        }
        
        public int getWaterColor() {
            return this.water;
        }
    }
}
