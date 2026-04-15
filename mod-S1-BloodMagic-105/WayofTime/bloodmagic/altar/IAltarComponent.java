// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public interface IAltarComponent
{
    @Nullable
    ComponentType getType(final World p0, final IBlockState p1, final BlockPos p2);
}
