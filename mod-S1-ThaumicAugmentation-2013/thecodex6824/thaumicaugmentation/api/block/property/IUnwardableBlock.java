// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IUnwardableBlock
{
    default boolean shouldBeUnwardable(final World world, final BlockPos pos, final IBlockState state, @Nullable final Entity warder) {
        return true;
    }
}
