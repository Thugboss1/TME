// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.tile.TileScreen;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.tile.TilePower;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockScreen extends XUBlockStatic
{
    public static final float SIZE = 0.1f;
    public static int maxSize;
    
    public BlockScreen() {
        super(Material.field_151576_e);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_HORIZONTAL, EnumFacing.SOUTH).addMetaProperty(TilePower.ENABLED_STATE).build();
    }
    
    @Override
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
        return true;
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBox(0.0f, 0.0f, 0.0f, 1.0f, 0.09804688f, 1.0f).setTextureSides("panel_bottom", 0, "panel_bottom", 1, "black_screen");
        model.rotateToSide((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL));
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileScreen();
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        if (facing == EnumFacing.DOWN || facing == EnumFacing.UP) {
            facing = placer.func_174811_aO().func_176734_d();
        }
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL, (Comparable)facing.func_176734_d());
    }
    
    static {
        BlockScreen.maxSize = -1;
    }
}
