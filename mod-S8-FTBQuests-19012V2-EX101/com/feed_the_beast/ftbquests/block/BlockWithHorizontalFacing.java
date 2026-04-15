// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockHorizontal;

public class BlockWithHorizontalFacing extends BlockHorizontal
{
    public BlockWithHorizontalFacing(final Material material, final MapColor color) {
        super(material, color);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockWithHorizontalFacing.field_185512_D, (Comparable)EnumFacing.NORTH));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockWithHorizontalFacing.field_185512_D });
    }
    
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockWithHorizontalFacing.field_185512_D, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockWithHorizontalFacing.field_185512_D)).func_176736_b();
    }
    
    @Deprecated
    public IBlockState func_185499_a(final IBlockState state, final Rotation rotation) {
        return state.func_177226_a((IProperty)BlockWithHorizontalFacing.field_185512_D, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockWithHorizontalFacing.field_185512_D)));
    }
    
    @Deprecated
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)BlockWithHorizontalFacing.field_185512_D)));
    }
    
    @Deprecated
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockWithHorizontalFacing.field_185512_D, (Comparable)placer.func_174811_aO().func_176734_d());
    }
}
