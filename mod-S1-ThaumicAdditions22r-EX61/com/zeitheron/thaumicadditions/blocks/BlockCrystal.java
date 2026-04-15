// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import java.util.Iterator;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.internal.blocks.IItemBlock;
import thaumcraft.api.crafting.IInfusionStabiliserExt;
import com.zeitheron.hammercore.internal.blocks.base.IBlockOrientable;
import com.zeitheron.thaumicadditions.tiles.TileCrystalBlock;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockCrystal extends BlockDeviceHC<TileCrystalBlock> implements IBlockOrientable, IInfusionStabiliserExt, IItemBlock
{
    public final ItemCrystalBlock itemBlock;
    
    public BlockCrystal() {
        super(Material.field_151576_e, (Class)TileCrystalBlock.class, "crystal_block");
        this.itemBlock = new ItemCrystalBlock();
    }
    
    public int getColor(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final int tintIndex) {
        final TileCrystalBlock tcb = (TileCrystalBlock)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileCrystalBlock.class);
        if (tcb != null) {
            return tcb.getAspect().getColor();
        }
        return 16777215;
    }
    
    public int getColor(final ItemStack stack, final int tintIndex) {
        return AspectUtil.getAspectFromCrystalBlockStack(stack).getColor();
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        super.func_149666_a(itemIn, (NonNullList)items);
        for (final Aspect a : Aspect.aspects.values()) {
            items.add((Object)AspectUtil.crystalBlock(a));
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)IBlockOrientable.FACING, (Comparable)facing);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        TileCrystalBlock tcb = (TileCrystalBlock)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileCrystalBlock.class);
        if (tcb == null) {
            tcb = new TileCrystalBlock();
        }
        tcb.setAspect(AspectUtil.getAspectFromCrystalBlockStack(stack));
        worldIn.func_175690_a(pos, (TileEntity)tcb);
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileCrystalBlock tcb = (TileCrystalBlock)Cast.cast((Object)world.func_175625_s(pos), (Class)TileCrystalBlock.class);
        return (tcb != null) ? AspectUtil.crystalBlock(tcb.getAspect()) : super.getPickBlock(state, target, world, pos, player);
    }
    
    public boolean canStabaliseInfusion(final World worldIn, final BlockPos pos) {
        return true;
    }
    
    public float getStabilizationAmount(final World world, final BlockPos pos) {
        return 0.015f;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess p_193383_1_, final IBlockState p_193383_2_, final BlockPos p_193383_3_, final EnumFacing p_193383_4_) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public ItemBlock getItemBlock() {
        return this.itemBlock;
    }
    
    public class ItemCrystalBlock extends ItemBlock
    {
        public ItemCrystalBlock() {
            super((Block)BlockCrystal.this);
        }
        
        public String func_77653_i(final ItemStack stack) {
            return super.func_77653_i(stack).replace("@ASPECT", AspectUtil.getAspectFromCrystalBlockStack(stack).getName());
        }
    }
}
