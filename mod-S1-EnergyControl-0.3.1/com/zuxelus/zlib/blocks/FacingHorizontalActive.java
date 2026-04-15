// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.blocks;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;

public abstract class FacingHorizontalActive extends FacingHorizontal
{
    public static final PropertyBool ACTIVE;
    
    public FacingHorizontalActive(final Material material) {
        super(material);
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return super.func_176203_a(meta).func_177226_a((IProperty)FacingHorizontalActive.ACTIVE, (Comparable)(meta > 3));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return state.func_177229_b((IProperty)FacingHorizontalActive.ACTIVE) ? (super.func_176201_c(state) + 4) : super.func_176201_c(state);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)FacingHorizontalActive.field_185512_D, (IProperty)FacingHorizontalActive.ACTIVE });
    }
    
    @Override
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return super.func_180642_a(world, pos, facing, hitZ, hitZ, hitZ, meta, placer).func_177226_a((IProperty)FacingHorizontalActive.ACTIVE, (Comparable)false);
    }
    
    static {
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
