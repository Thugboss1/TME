// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock.component;

import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;

public class AnyComponent extends MultiblockComponent
{
    public AnyComponent(final BlockPos relPos, final IBlockState state) {
        super(relPos, state);
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return !state.func_177230_c().isAir(state, (IBlockAccess)world, pos) && state.func_185890_d((IBlockAccess)world, pos) != null;
    }
}
