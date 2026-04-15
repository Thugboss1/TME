// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.ghostbuster;

import net.minecraft.world.chunk.Chunk;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class GhostBusterSafeAccessors
{
    public static IBlockState getBlockState(final IBlockAccess access, final BlockPos pos) {
        if (access instanceof World) {
            if (!((World)access).func_189509_E(pos)) {
                final Chunk c = ((World)access).func_72863_F().func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
                if (c != null) {
                    return c.func_177435_g(pos);
                }
            }
            return Blocks.field_150350_a.func_176223_P();
        }
        return access.func_180495_p(pos);
    }
}
