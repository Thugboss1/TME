// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BlockFilterReplaceable$ implements BlockFilter
{
    public static final BlockFilterReplaceable$ MODULE$;
    
    static {
        new BlockFilterReplaceable$();
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c().func_149688_o(state).func_76222_j();
    }
    
    @Override
    public String getDescription() {
        return "[REPLACEABLE]";
    }
    
    private BlockFilterReplaceable$() {
        MODULE$ = this;
    }
}
