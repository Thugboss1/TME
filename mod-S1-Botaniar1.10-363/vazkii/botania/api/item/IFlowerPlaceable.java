// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.item.ItemStack;

public interface IFlowerPlaceable
{
    IBlockState getBlockToPlaceByFlower(final ItemStack p0, final SubTileEntity p1, final BlockPos p2);
    
    void onBlockPlacedByFlower(final ItemStack p0, final SubTileEntity p1, final BlockPos p2);
}
