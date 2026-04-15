// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.util.function.Consumer;
import java.util.ArrayList;
import net.minecraft.world.biome.Biome;
import java.util.List;

public class BiomeHelper
{
    public static List<Biome> getAllBiomes() {
        final List<Biome> biomes = new ArrayList<Biome>();
        Biome.field_185377_q.forEach((Consumer)biomes::add);
        return biomes;
    }
}
