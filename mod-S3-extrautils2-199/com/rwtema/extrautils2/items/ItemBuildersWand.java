// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemBlock;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemBuildersWand extends ItemSelectionWand
{
    public ItemBuildersWand(final String name, final int range, final String texture, final float[] col) {
        super(texture, name, col, range);
    }
    
    @Override
    protected boolean initialCheck(final World world, final BlockPos pos, final EnumFacing facing, final ItemStack itemStack, final IBlockState state) {
        return !state.func_177230_c().func_176198_a(world, pos.func_177972_a(facing), facing) || !CompatHelper.canPlaceBlockHere(world, state.func_177230_c(), pos.func_177972_a(facing), false, facing, null, itemStack);
    }
    
    @Override
    protected int getNumBlocks(final EntityPlayer player, final int maxBlocks, final ItemStack itemStack, final boolean grassBlock) {
        int numBlocks = 0;
        if (this.hasTileEntity(itemStack)) {
            return numBlocks;
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if (StackHelper.isNonNull(stack)) {
                if ((stack.func_77973_b() == itemStack.func_77973_b() && stack.func_77952_i() == itemStack.func_77952_i()) || (grassBlock && stack.func_77973_b() == Item.func_150898_a(Blocks.field_150346_d))) {
                    if (player.field_71075_bZ.field_75098_d) {
                        numBlocks = maxBlocks;
                        break;
                    }
                    numBlocks += StackHelper.getStacksize(stack);
                }
                if (numBlocks >= maxBlocks) {
                    numBlocks = maxBlocks;
                    break;
                }
            }
        }
        return numBlocks;
    }
    
    @Override
    protected boolean checkAndAddBlocks(final EntityPlayer player, final World world, final EnumFacing facing, final ItemStack itemStack, final Block block, final IBlockState state, final PositionPool pool, final BlockPos pos, final List<BlockPos> blocks) {
        final BlockPos loc = pool.offset(pos, facing);
        if (!player.func_175151_a(loc, facing, itemStack)) {
            return false;
        }
        final TileEntity tileEntity = world.func_175625_s(loc);
        if (tileEntity != null && TileEntity.func_190559_a((Class)tileEntity.getClass()) == null) {
            return false;
        }
        if (!CompatHelper.canPlaceBlockHere(world, block, loc, false, facing, null, itemStack)) {
            return false;
        }
        blocks.add(loc);
        return true;
    }
    
    public boolean hasTileEntity(@Nonnull final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemBlock && ((ItemBlock)stack.func_77973_b()).func_179223_d().func_149716_u();
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUseBase(final ItemStack itemStack, final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        if (!player.field_71075_bZ.field_75099_e) {
            return EnumActionResult.FAIL;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        final ItemStack pickBlock = this.getStack(world, pos);
        final List<BlockPos> blocks = this.getPotentialBlocks(player, world, pos, side, this.range, pickBlock, blockState, block);
        if (blocks.isEmpty()) {
            return EnumActionResult.FAIL;
        }
        int slot = 0;
        final int origSlot = player.field_71071_by.field_70461_c;
        final ItemStack origStack = player.field_71071_by.func_70301_a(origSlot);
        if (!InventoryPlayer.func_184435_e(origSlot) || StackHelper.isNull(origStack)) {
            return EnumActionResult.FAIL;
        }
        final boolean grassBlock = block == Blocks.field_150349_c || block == Blocks.field_150391_bh;
        for (final BlockPos p : blocks) {
            ItemStack stackInSlot = null;
            while (slot < player.field_71071_by.func_70302_i_()) {
                if (slot != origSlot) {
                    stackInSlot = player.field_71071_by.func_70301_a(slot);
                    if (!StackHelper.isNull(stackInSlot)) {
                        if (stackInSlot.func_77973_b() == pickBlock.func_77973_b() && stackInSlot.func_77952_i() == pickBlock.func_77952_i()) {
                            break;
                        }
                        if (grassBlock && stackInSlot.func_77973_b() == Item.func_150898_a(Blocks.field_150346_d)) {
                            break;
                        }
                        if (this.hasTileEntity(stackInSlot)) {
                            break;
                        }
                    }
                }
                ++slot;
            }
            if (slot >= player.field_71071_by.func_70302_i_()) {
                break;
            }
            if (StackHelper.isNull(stackInSlot)) {
                break;
            }
            player.field_71071_by.func_70299_a(origSlot, stackInSlot.func_77946_l());
            stackInSlot.func_179546_a(player, world, p, EnumHand.MAIN_HAND, side, hitX, hitY, hitZ);
            if (!player.func_184812_l_()) {
                player.field_71071_by.func_70299_a(slot, player.field_71071_by.func_70301_a(origSlot));
            }
            player.field_71071_by.func_70299_a(origSlot, origStack);
            player.field_71071_by.func_70296_d();
            if (!(player instanceof EntityPlayerMP)) {
                continue;
            }
            ((EntityPlayerMP)player).field_71133_b.func_184103_al().func_72385_f((EntityPlayerMP)player);
        }
        return EnumActionResult.SUCCESS;
    }
}
