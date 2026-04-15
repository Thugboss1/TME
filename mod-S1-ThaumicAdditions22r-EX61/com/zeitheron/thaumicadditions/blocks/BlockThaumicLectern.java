// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.entity.EntityLivingBase;
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockThaumicLectern extends Block
{
    public BlockThaumicLectern() {
        super(Material.field_151575_d);
        this.func_149663_c("thaumic_lectern");
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149711_c(1.5f);
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        ItemsTC.thaumonomicon.func_77659_a(worldIn, playerIn, hand);
        return true;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IBlockHorizontal.FACING });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)IBlockHorizontal.FACING)).func_176736_b();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)EnumFacing.field_176754_o[meta % 4]);
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
}
