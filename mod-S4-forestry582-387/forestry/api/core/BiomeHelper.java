// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import java.util.HashMap;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.world.biome.Biome;
import java.util.Map;

public class BiomeHelper
{
    private static final Map<Biome, Boolean> isBiomeHellishCache;
    
    public static boolean isBiomeHellish(final Biome biomeGen) {
        if (BiomeHelper.isBiomeHellishCache.containsKey(biomeGen)) {
            return BiomeHelper.isBiomeHellishCache.get(biomeGen);
        }
        final boolean isBiomeHellish = BiomeDictionary.hasType(biomeGen, BiomeDictionary.Type.NETHER);
        BiomeHelper.isBiomeHellishCache.put(biomeGen, isBiomeHellish);
        return isBiomeHellish;
    }
    
    static {
        isBiomeHellishCache = new HashMap<Biome, Boolean>();
    }
}
