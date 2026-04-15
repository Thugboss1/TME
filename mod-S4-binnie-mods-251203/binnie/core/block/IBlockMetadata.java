// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.ITileEntityProvider;

public interface IBlockMetadata extends ITileEntityProvider
{
    int getPlacedMeta(final ItemStack p0, final World p1, final BlockPos p2, final EnumFacing p3);
    
    int getDroppedMeta(final IBlockState p0, final int p1);
    
    String getDisplayName(final ItemStack p0);
}
