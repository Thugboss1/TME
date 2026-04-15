// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture.hives;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IHiveGen
{
    @Nullable
    BlockPos getPosForHive(final World p0, final int p1, final int p2);
    
    boolean isValidLocation(final World p0, final BlockPos p1);
    
    boolean canReplace(final IBlockState p0, final World p1, final BlockPos p2);
}
