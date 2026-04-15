// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.block.state.BlockFaceShape;
import java.util.Collection;
import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public abstract class BlockCompat extends Block
{
    public BlockCompat(final Material blockMaterialIn, final MapColor blockMapColorIn) {
        super(blockMaterialIn, blockMapColorIn);
    }
    
    public BlockCompat(final Material materialIn) {
        super(materialIn);
    }
    
    public static IBlockState invokeGetStateForPlacement(final Block block, final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand, final ItemStack stack) {
        return block.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
    }
    
    public static PlayerInteractEvent.RightClickBlock onRightClickBlock(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final BlockPos pos, final EnumFacing side, final Vec3d vec3d) {
        return ForgeHooks.onRightClickBlock(player, hand, pos, side, vec3d);
    }
    
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
    }
    
    public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
    }
    
    public boolean onBlockActivatedBase(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public final void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        this.neighborChangedBase(state, worldIn, pos, blockIn);
    }
    
    public final void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        this.getSubBlocksBase(Item.func_150898_a((Block)this), tab, (List<ItemStack>)list);
    }
    
    public final boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return this.onBlockActivatedBase(worldIn, pos, state, playerIn, hand, playerIn.func_184586_b(hand), facing, hitX, hitY, hitZ);
    }
    
    @Nullable
    public AxisAlignedBB getCollisionBoundingBoxBase(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos) {
        return blockState.func_185900_c(blockAccess, pos);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, @Nonnull final IBlockAccess worldIn, @Nonnull final BlockPos pos) {
        return this.getCollisionBoundingBoxBase(blockState, worldIn, pos);
    }
    
    public void func_185477_a(final IBlockState state, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        this.addCollisionBoxToListBase(state, worldIn, pos, entityBox, collidingBoxes, entityIn);
    }
    
    public void addCollisionBoxToListBase(final IBlockState state, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, final Entity entityIn) {
    }
    
    @Nonnull
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockCompat.RANDOM;
        for (int count = this.quantityDropped(state, fortune, rand), i = 0; i < count; ++i) {
            final Item item = this.func_180660_a(state, rand, fortune);
            if (item != Items.field_190931_a) {
                stacks.add((Object)new ItemStack(item, 1, this.func_180651_a(state)));
            }
        }
        return (List<ItemStack>)stacks;
    }
    
    public void getDrops(@Nonnull final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        drops.addAll((Collection)this.getDrops(world, pos, state, fortune));
    }
    
    public boolean causesDownwardCurrent(final IBlockAccess worldIn, @Nonnull final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess p_193383_1_, final IBlockState p_193383_2_, final BlockPos p_193383_3_, final EnumFacing p_193383_4_) {
        return this.isSideSolid(p_193383_2_, p_193383_1_, p_193383_3_, p_193383_4_) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
}
