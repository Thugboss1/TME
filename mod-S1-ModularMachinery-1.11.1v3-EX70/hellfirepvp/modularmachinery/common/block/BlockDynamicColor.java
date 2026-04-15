// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;

public interface BlockDynamicColor
{
    int getColorMultiplier(final IBlockState p0, @Nullable final IBlockAccess p1, @Nullable final BlockPos p2, final int p3);
}
