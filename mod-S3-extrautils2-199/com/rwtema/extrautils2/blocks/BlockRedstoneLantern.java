// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxSingleQuad;
import com.rwtema.extrautils2.backend.model.UV;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.properties.PropertyInteger;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockRedstoneLantern extends XUBlockStatic
{
    static final PropertyInteger POWER;
    final int[][] TEXTURE_NUMBER_BOUNDS;
    
    public BlockRedstoneLantern() {
        this.TEXTURE_NUMBER_BOUNDS = new int[][] { { 0, 0, 5 }, { 6, 0, 5 }, { 12, 0, 5 }, { 18, 0, 5 }, { 24, 0, 5 }, { 0, 8, 5 }, { 6, 8, 5 }, { 12, 8, 5 }, { 18, 8, 5 }, { 24, 8, 5 }, { 0, 16, 9 }, { 10, 16, 9 }, { 20, 16, 9 }, { 0, 24, 9 }, { 10, 24, 9 }, { 20, 24, 9 } };
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addWorldProperties((IProperty)BlockRedstoneLantern.POWER).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final int v = (int)state.func_177229_b((IProperty)BlockRedstoneLantern.POWER);
        final BoxModel model = new BoxModel();
        final float eps = 1.0E-4f;
        final float par5 = 0.0625f + eps;
        final float par6 = 0.9375f - eps;
        model.addBox(par5, par5, par5, par6, par6, par6, "redstone_lantern").setLayer(BlockRenderLayer.CUTOUT);
        final float x01 = 0.065625f;
        final float x2 = 0.934375f;
        final Box redstone_box = new Box(x01, x01, x01, x2, x2, x2).setTexture("redstone_lantern");
        redstone_box.setTextureBounds(new float[][] { { 15.0f, (float)v, 16.0f, (float)(v + 1) }, { 15.0f, (float)v, 16.0f, (float)(v + 1) }, { 15.0f, (float)v, 16.0f, (float)(v + 1) }, { 15.0f, (float)v, 16.0f, (float)(v + 1) }, { 15.0f, (float)v, 16.0f, (float)(v + 1) }, { 15.0f, (float)v, 16.0f, (float)(v + 1) } });
        model.add(redstone_box);
        final int[] bounds = this.TEXTURE_NUMBER_BOUNDS[v];
        final int x3 = bounds[0];
        final int y = bounds[1];
        final int w = bounds[2];
        final int h = 7;
        final float u0 = x3 / 32.0f;
        final float u2 = (x3 + w) / 32.0f;
        final float v2 = 1.0f - (y + h) / 32.0f;
        final float v3 = 1.0f - y / 32.0f;
        final float x4 = (16 - w) / 16.0f / 2.0f;
        final float x5 = (16 + w) / 16.0f / 2.0f;
        final float z0 = (16 - h) / 16.0f / 2.0f;
        final float z2 = (16 + h) / 16.0f / 2.0f;
        for (final EnumFacing facing : EnumFacing.values()) {
            model.add(new BoxSingleQuad(new UV[] { new UV(x4, 0.0625f, z0, u0, v2), new UV(x5, 0.0625f, z0, u2, v2), new UV(x5, 0.0625f, z2, u2, v3), new UV(x4, 0.0625f, z2, u0, v3) }).setTexture("redstone_lantern_numbers").rotateToSide(facing).setLayer(BlockRenderLayer.CUTOUT));
        }
        return model;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean onBlockActivatedBase(final World worldIn, final BlockPos pos, IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            if (playerIn.func_70093_af()) {
                final int value = (int)state.func_177229_b((IProperty)BlockRedstoneLantern.POWER) - 1;
                state = state.func_177226_a((IProperty)BlockRedstoneLantern.POWER, (Comparable)((value < 0) ? 15 : value));
            }
            else {
                state = state.func_177231_a((IProperty)BlockRedstoneLantern.POWER);
            }
            worldIn.func_180501_a(pos, state, 3);
            final float f = 0.5f + 0.1f * (int)state.func_177229_b((IProperty)BlockRedstoneLantern.POWER) / 15.0f;
            worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187750_dc, SoundCategory.BLOCKS, 0.3f, f);
            CompatHelper.notifyNeighborsOfStateChange(worldIn, pos, this);
            for (final EnumFacing facing : EnumFacing.values()) {
                CompatHelper.notifyNeighborsOfStateChange(worldIn, pos.func_177972_a(facing), this);
            }
        }
        return true;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return (int)blockState.func_177229_b((IProperty)BlockRedstoneLantern.POWER);
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final EnumFacing.Axis axis = side.func_176740_k();
        if (axis != EnumFacing.Axis.Y) {
            final IBlockState state = blockAccess.func_180495_p(pos.func_177972_a(side.func_176734_d()));
            final Block block = state.func_177230_c();
            if (block == Blocks.field_150455_bV || block == Blocks.field_150441_bU) {
                final EnumFacing compFacing = (EnumFacing)state.func_177229_b((IProperty)BlockHorizontal.field_185512_D);
                if (compFacing.func_176740_k() != axis) {
                    return (int)blockState.func_177229_b((IProperty)BlockRedstoneLantern.POWER);
                }
            }
        }
        return 0;
    }
    
    static {
        POWER = PropertyInteger.func_177719_a("power", 0, 15);
    }
}
