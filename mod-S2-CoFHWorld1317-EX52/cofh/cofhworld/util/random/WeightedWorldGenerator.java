// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util.random;

import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.util.WeightedRandom;

public final class WeightedWorldGenerator extends WeightedRandom.Item
{
    public final WorldGenerator generator;
    
    public WeightedWorldGenerator(final WorldGenerator worldgen) {
        this(worldgen, 100);
    }
    
    public WeightedWorldGenerator(final WorldGenerator worldgen, final int weight) {
        super(weight);
        this.generator = worldgen;
    }
}
