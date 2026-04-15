// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.incense;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ITranquilityHandler
{
    TranquilityStack getTranquilityOfBlock(final World p0, final BlockPos p1, final Block p2, final IBlockState p3);
}
