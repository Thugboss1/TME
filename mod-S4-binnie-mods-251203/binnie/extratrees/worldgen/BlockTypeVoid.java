// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.worldgen;

import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import forestry.api.world.ITreeGenData;
import net.minecraft.world.World;

public class BlockTypeVoid implements WorldGenBlockType
{
    @Override
    public void setBlock(final World world, final ITreeGenData tree, final BlockPos pos, final Random random) {
        world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 2);
        if (world.func_175625_s(pos) != null) {
            world.func_175713_t(pos);
        }
    }
}
