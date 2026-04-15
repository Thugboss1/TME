// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.misc;

import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.common.lib.utils.BlockStateUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockTW;

public class BlockPrimordialAcceleratorTerminus extends BlockTW implements IBlockFacingHorizontal
{
    public BlockPrimordialAcceleratorTerminus() {
        super(Material.field_151576_e, "primordial_accelerator_terminus");
        this.func_149672_a(SoundType.field_185851_d);
        final IBlockState blockState = this.field_176227_L.func_177621_b();
        blockState.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)EnumFacing.NORTH);
        this.func_180632_j(blockState);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        final EnumFacing placerFacing = placer.func_174811_aO();
        return this.func_176223_P().func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)(placer.func_70093_af() ? placerFacing : placerFacing.func_176734_d()));
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176223_P();
        try {
            EnumFacing facing = BlockStateUtils.getFacing(meta);
            if (facing == EnumFacing.DOWN || facing == EnumFacing.UP) {
                facing = EnumFacing.NORTH;
            }
            state = state.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)facing);
        }
        catch (final Exception e) {
            ThaumicWonders.LOGGER.catching((Throwable)e);
        }
        return state;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)IBlockFacingHorizontal.FACING)).func_176745_a();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IBlockFacingHorizontal.FACING });
    }
}
