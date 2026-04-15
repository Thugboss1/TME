// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IFlowerGrowthRule
{
    @Deprecated
    boolean growFlower(final IFlowerGrowthHelper p0, final String p1, final World p2, final BlockPos p3);
    
    default boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos, final Collection<IBlockState> potentialFlowers) {
        return this.growFlower(helper, flowerType, world, pos);
    }
}
