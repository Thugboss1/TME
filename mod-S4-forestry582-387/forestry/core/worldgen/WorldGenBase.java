// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.worldgen;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class WorldGenBase extends WorldGenerator
{
    public final boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        return this.generate(world, random, pos, false);
    }
    
    public boolean generate(final World world, final Random random, final BlockPos pos, final boolean forced) {
        return false;
    }
}
