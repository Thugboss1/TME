// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.tileentity.TileChannel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockChannel extends ItemBlock
{
    public ItemBlockChannel(final Block block) {
        super(block);
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean result = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (result) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileChannel) {
                ((TileChannel)te).onPlaceBlock(side, player.func_70093_af());
            }
        }
        return result;
    }
}
