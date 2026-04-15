// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.backend.XUItemBlock;

public class ItemBlockPipe extends XUItemBlock
{
    public ItemBlockPipe(final Block block) {
        super(block);
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUse(final ItemStack stack, @Nonnull final EntityPlayer playerIn, final World worldIn, @Nonnull final BlockPos pos, final EnumHand hand, @Nonnull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (StackHelper.isNull(stack) || StackHelper.isEmpty(stack)) {
            return EnumActionResult.FAIL;
        }
        if (!playerIn.func_175151_a(pos, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        if (!BlockTransferHolder.placePipe(worldIn, pos, playerIn) && !BlockTransferHolder.placePipe(worldIn, pos.func_177972_a(facing), playerIn)) {
            return EnumActionResult.FAIL;
        }
        final SoundType soundtype = Blocks.field_150348_b.func_185467_w();
        worldIn.func_184133_a(playerIn, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
        StackHelper.decrease(stack);
        return EnumActionResult.SUCCESS;
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState newState) {
        return BlockTransferHolder.placePipe(world, pos, player);
    }
    
    public boolean func_179222_a(final World worldIn, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final EntityPlayer player, @Nonnull final ItemStack stack) {
        return super.func_179222_a(worldIn, pos, side, player, stack) || this.checkPos(worldIn, pos) || this.checkPos(worldIn, pos.func_177972_a(side));
    }
    
    public boolean checkPos(final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        return tileEntity instanceof TileTransferHolder && ((TileTransferHolder)tileEntity).centerPipe == null;
    }
}
