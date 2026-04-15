// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockQuarryProxy extends XUBlockStatic
{
    public BlockQuarryProxy() {
        this.func_149715_a(1.0f);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_ALL, EnumFacing.DOWN).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel boxes = BoxModel.newStandardBlock("quantum_quarry_side").setTextures(EnumFacing.DOWN, "quantum_quarry_bottom", EnumFacing.UP, "quantum_quarry_top");
        boxes.rotateToSide((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL));
        return boxes;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileQuarryProxy((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL));
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)facing.func_176734_d());
    }
    
    public boolean func_176198_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, final EnumFacing side) {
        return worldIn.func_175625_s(pos.func_177967_a(side, -1)) instanceof TileQuarry;
    }
}
