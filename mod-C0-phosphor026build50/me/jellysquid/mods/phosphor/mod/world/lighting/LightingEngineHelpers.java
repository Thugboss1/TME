// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mod.world.lighting;

import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;

public class LightingEngineHelpers
{
    private static final IBlockState DEFAULT_BLOCK_STATE;
    
    static IBlockState posToState(final BlockPos pos, final Chunk chunk) {
        return posToState(pos, chunk.func_76587_i()[pos.func_177956_o() >> 4]);
    }
    
    static IBlockState posToState(final BlockPos pos, final ExtendedBlockStorage section) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        if (section != Chunk.field_186036_a) {
            final int i = section.field_177488_d.field_186021_b.func_188142_a((y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF));
            if (i != 0) {
                final IBlockState state = section.field_177488_d.field_186022_c.func_186039_a(i);
                if (state != null) {
                    return state;
                }
            }
        }
        return LightingEngineHelpers.DEFAULT_BLOCK_STATE;
    }
    
    static {
        DEFAULT_BLOCK_STATE = Blocks.field_150350_a.func_176223_P();
    }
}
