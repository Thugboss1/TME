// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.WeightedRandom;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.ArrayList;
import cofh.cofhworld.util.random.WeightedWorldGenerator;
import java.util.List;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenMulti extends WorldGenerator
{
    private final List<WeightedWorldGenerator> generators;
    
    public WorldGenMulti(final ArrayList<WeightedWorldGenerator> values) {
        this.generators = values;
    }
    
    public void func_175904_e() {
        for (final WeightedWorldGenerator gen : this.generators) {
            gen.generator.func_175904_e();
        }
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        final WeightedWorldGenerator gen = (WeightedWorldGenerator)WeightedRandom.func_76271_a(random, (List)this.generators);
        return gen.generator.func_180709_b(world, random, pos);
    }
}
