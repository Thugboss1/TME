// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IFarmable
{
    @Deprecated
    default boolean isSaplingAt(final World world, final BlockPos pos) {
        return false;
    }
    
    default boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return this.isSaplingAt(world, pos);
    }
    
    @Nullable
    ICrop getCropAt(final World p0, final BlockPos p1, final IBlockState p2);
    
    boolean isGermling(final ItemStack p0);
    
    default void addInformation(final IFarmableInfo info) {
    }
    
    boolean isWindfall(final ItemStack p0);
    
    boolean plantSaplingAt(final EntityPlayer p0, final ItemStack p1, final World p2, final BlockPos p3);
}
