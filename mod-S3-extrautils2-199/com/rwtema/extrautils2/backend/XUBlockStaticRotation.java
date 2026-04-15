// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;

public abstract class XUBlockStaticRotation extends XUBlockStatic
{
    public XUBlockStaticRotation(final Material materialIn) {
        super(materialIn);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        XUBlockStateCreator.Builder builder = new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_HORIZONTAL, EnumFacing.SOUTH);
        builder = this.addBuildStateProperties(builder);
        return builder.build();
    }
    
    protected XUBlockStateCreator.Builder addBuildStateProperties(final XUBlockStateCreator.Builder builder) {
        return builder;
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = this.createBaseModel(state.func_177226_a((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL, (Comparable)EnumFacing.NORTH));
        model.rotateY((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL));
        return model;
    }
    
    protected abstract BoxModel createBaseModel(final IBlockState p0);
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL, (Comparable)placer.func_174811_aO());
    }
}
