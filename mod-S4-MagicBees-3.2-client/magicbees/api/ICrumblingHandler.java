// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface ICrumblingHandler
{
    void addCrumblingHandler(@Nonnull final ItemStack p0, @Nonnull final ItemStack p1);
    
    void addCrumblingHandler(@Nonnull final ItemStack p0, @Nonnull final IBlockState p1);
    
    boolean crumble(final World p0, final BlockPos p1);
}
