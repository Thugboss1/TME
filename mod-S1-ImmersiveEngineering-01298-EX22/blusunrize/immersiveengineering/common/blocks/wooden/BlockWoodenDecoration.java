// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalDecoration1;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.BlockFence;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;

public class BlockWoodenDecoration extends IELadderBlock<BlockTypes_WoodenDecoration>
{
    public BlockWoodenDecoration() {
        super("wooden_decoration", Material.field_151575_d, PropertyEnum.func_177709_a("type", (Class)BlockTypes_WoodenDecoration.class), ItemBlockIEBase.class, new Object[] { BlockFence.field_176526_a, BlockFence.field_176527_M, BlockFence.field_176528_N, BlockFence.field_176525_b });
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setBlockLayer(BlockRenderLayer.CUTOUT);
        this.setAllNotNormalBlock();
        this.field_149786_r = 0;
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (meta == 0 && !itemBlock) {
            return "fence";
        }
        return null;
    }
    
    public boolean canBeConnectedTo(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final int meta = this.func_176201_c(world.func_180495_p(pos));
        if (meta == BlockTypes_WoodenDecoration.FENCE.getMeta()) {
            final IBlockState connector = world.func_180495_p(pos.func_177972_a(facing));
            return connector.func_177230_c() instanceof BlockMetalDecoration1 && this.func_176201_c(connector) == meta;
        }
        return super.canBeConnectedTo(world, pos, facing);
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        return meta == BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta() || super.isSideSolid(state, world, pos, side);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_WoodenDecoration.FENCE.getMeta()) {
            return (side != EnumFacing.UP && side != EnumFacing.DOWN) ? BlockFaceShape.MIDDLE_POLE : BlockFaceShape.CENTER;
        }
        return BlockFaceShape.SOLID;
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta()) {
            final IBlockState state2 = world.func_180495_p(pos.func_177972_a(side));
            if (this.equals(state2.func_177230_c())) {
                final int meta2 = this.func_176201_c(state2);
                return meta2 != BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta();
            }
        }
        return super.func_176225_a(state, world, pos, side);
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        if (this.func_176201_c(state) == BlockTypes_WoodenDecoration.FENCE.getMeta()) {
            for (final EnumFacing f : EnumFacing.field_176754_o) {
                state = state.func_177226_a((IProperty)((f == EnumFacing.NORTH) ? BlockFence.field_176526_a : ((f == EnumFacing.SOUTH) ? BlockFence.field_176527_M : ((f == EnumFacing.WEST) ? BlockFence.field_176528_N : BlockFence.field_176525_b))), (Comparable)Utils.canFenceConnectTo(world, pos, f, this.field_149764_J));
            }
        }
        return state;
    }
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        state = state.func_185899_b((IBlockAccess)worldIn, pos);
        if (this.func_176201_c(state) == BlockTypes_WoodenDecoration.FENCE.getMeta()) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, BlockFence.field_185671_f);
            if (state.func_177229_b((IProperty)BlockFence.field_176526_a)) {
                func_185492_a(pos, entityBox, (List)collidingBoxes, BlockFence.field_185668_C);
            }
            if (state.func_177229_b((IProperty)BlockFence.field_176525_b)) {
                func_185492_a(pos, entityBox, (List)collidingBoxes, BlockFence.field_185669_D);
            }
            if (state.func_177229_b((IProperty)BlockFence.field_176527_M)) {
                func_185492_a(pos, entityBox, (List)collidingBoxes, BlockFence.field_185672_g);
            }
            if (state.func_177229_b((IProperty)BlockFence.field_176528_N)) {
                func_185492_a(pos, entityBox, (List)collidingBoxes, BlockFence.field_185667_B);
            }
        }
        else {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375));
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_WoodenDecoration.FENCE.getMeta()) {
            return new AxisAlignedBB(Utils.canFenceConnectTo(world, pos, EnumFacing.WEST, this.field_149764_J) ? 0.0 : 0.375, 0.0, Utils.canFenceConnectTo(world, pos, EnumFacing.NORTH, this.field_149764_J) ? 0.0 : 0.375, Utils.canFenceConnectTo(world, pos, EnumFacing.EAST, this.field_149764_J) ? 1.0 : 0.625, 1.0, Utils.canFenceConnectTo(world, pos, EnumFacing.SOUTH, this.field_149764_J) ? 1.0 : 0.625);
        }
        if (meta == BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta()) {
            return BlockWoodenDecoration.field_185505_j;
        }
        return super.func_185496_a(state, world, pos);
    }
    
    private static int getBoundingBoxIdx(final IBlockState state) {
        int i = 0;
        if (state.func_177229_b((IProperty)BlockFence.field_176526_a)) {
            i |= 1 << EnumFacing.NORTH.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockFence.field_176525_b)) {
            i |= 1 << EnumFacing.EAST.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockFence.field_176527_M)) {
            i |= 1 << EnumFacing.SOUTH.func_176736_b();
        }
        if (state.func_177229_b((IProperty)BlockFence.field_176528_N)) {
            i |= 1 << EnumFacing.WEST.func_176736_b();
        }
        return i;
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return world.func_180495_p(pos).func_177229_b((IProperty)this.property) == BlockTypes_WoodenDecoration.SCAFFOLDING;
    }
    
    @Nullable
    public PathNodeType getAiPathNodeType(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177229_b((IProperty)this.property) == BlockTypes_WoodenDecoration.FENCE) {
            return PathNodeType.FENCE;
        }
        return super.getAiPathNodeType(state, world, pos);
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177229_b((IProperty)this.property) == BlockTypes_WoodenDecoration.FENCE || super.canPlaceTorchOnTop(state, world, pos);
    }
}
