// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenConsecutive extends WorldGenerator
{
    private final WorldGenerator[] generators;
    private int generatorIndex;
    
    public WorldGenConsecutive(final List<WorldGenerator> values) {
        this.generators = values.toArray(new WorldGenerator[values.size()]);
    }
    
    public void func_175904_e() {
        this.generatorIndex = 0;
        for (final WorldGenerator gen : this.generators) {
            gen.func_175904_e();
        }
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        this.generatorIndex = (this.generatorIndex + 1) % this.generators.length;
        return this.generators[this.generatorIndex].func_180709_b(world, rand, pos);
    }
}
