// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BlockFilterLeaves$ implements BlockFilter
{
    public static final BlockFilterLeaves$ MODULE$;
    
    static {
        new BlockFilterLeaves$();
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c().isLeaves(state, (IBlockAccess)world, pos);
    }
    
    @Override
    public String getDescription() {
        return "[LEAVES]";
    }
    
    private BlockFilterLeaves$() {
        MODULE$ = this;
    }
}
