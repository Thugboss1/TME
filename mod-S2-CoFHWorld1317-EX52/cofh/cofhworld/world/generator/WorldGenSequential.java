// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenSequential extends WorldGenerator
{
    private final WorldGenerator[] generators;
    
    public WorldGenSequential(final List<WorldGenerator> values) {
        this.generators = values.toArray(new WorldGenerator[values.size()]);
    }
    
    public void func_175904_e() {
        for (final WorldGenerator gen : this.generators) {
            gen.func_175904_e();
        }
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        final WorldGenerator[] generators = this.generators;
        boolean r = false;
        for (int i = 0, e = generators.length; i < e; ++i) {
            final WorldGenerator gen = generators[i];
            r |= gen.func_180709_b(world, random, pos);
        }
        return r;
    }
}
