// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IPlacementUtilItem
{
    boolean onBlockPlacement(final ItemStack p0, final World p1, final BlockPos p2, final IBlockState p3, final EntityPlayer p4);
}
