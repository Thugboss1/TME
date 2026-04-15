// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import com.feed_the_beast.ftbquests.tile.TileQuestBarrier;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockBarrier extends ItemBlock
{
    public ItemBlockBarrier(final Block block) {
        super(block);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            final TileEntity tileEntity = world.func_175625_s(pos.func_177972_a(side.func_176734_d()));
            if (tileEntity instanceof TileQuestBarrier) {
                final TileEntity barrier = world.func_175625_s(pos);
                if (barrier instanceof TileQuestBarrier) {
                    ((TileQuestBarrier)barrier).object = ((TileQuestBarrier)tileEntity).object;
                    barrier.func_70296_d();
                    BlockUtils.notifyBlockUpdate(world, pos, newState);
                }
            }
            return true;
        }
        return false;
    }
}
