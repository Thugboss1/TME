// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import java.util.function.ToIntFunction;
import java.util.function.ToDoubleFunction;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.backend.XUBlock;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockOneWay extends XUBlockStatic
{
    public BlockOneWay() {
        super(Material.field_151592_s);
    }
    
    @Override
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return side == base_state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuBlockState.getStateFromDropMeta(meta).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)FacingHelper.getDirectionFromEntityLiving(pos, placer));
    }
    
    public float func_185485_f(final IBlockState state) {
        return 1.0f;
    }
    
    @Override
    public boolean func_149637_q(final IBlockState state) {
        return super.func_149637_q(state);
    }
    
    @Override
    public boolean func_149721_r(final IBlockState state) {
        return super.func_149721_r(state);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return super.isNormalCube(state, world, pos);
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_ALL, EnumFacing.NORTH).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = BoxModel.newStandardBlock(false);
        model.addBoxI(0, 0, 0, 16, 16, 16).setTexture("strange_glass_one_way_side").setTextureSides(EnumFacing.DOWN, "strange_glass_one_way", EnumFacing.UP, "strange_glass_one_way_opening").setInvisible(EnumFacing.UP);
        model.addBox(0.0f, 9.765625E-4f, 0.0f, 1.0f, 9.765625E-4f, 1.0f).setTextureSides(EnumFacing.UP, "strange_glass_one_way_reverse").setInvisible(EnumFacing.DOWN);
        model.setLayer(BlockRenderLayer.CUTOUT);
        model.renderAsNormalBlock = false;
        return model.rotateToSide((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL));
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final IBlockState otherState = blockAccess.func_180495_p(pos.func_177972_a(side));
        return (otherState != blockState || blockState.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL) == side) && !otherState.doesSideBlockRendering(blockAccess, pos.func_177972_a(side), side.func_176734_d());
    }
    
    @Override
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149751_l(final IBlockState state) {
        return true;
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Override
    public void addCollisionBoxToListBase(final IBlockState state, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, final Entity entityIn) {
        if (entityIn != null) {
            final AxisAlignedBB aabb = entityIn.func_174813_aQ();
            final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
            final double v = FacingHelper.aabbGetters.get(facing.func_176734_d()).applyAsDouble(aabb);
            final int vi = FacingHelper.blockPosGetters.get(facing.func_176740_k()).applyAsInt(pos);
            Label_0106: {
                if (facing.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
                    if (vi >= v) {
                        break Label_0106;
                    }
                }
                else if (vi + 1 <= v) {
                    break Label_0106;
                }
                return;
            }
            final AxisAlignedBB bb = Block.field_185505_j.func_186670_a(pos);
            if (bb.func_72326_a(entityBox)) {
                collidingBoxes.add(bb);
            }
        }
    }
}
