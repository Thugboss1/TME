// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.BlockFence;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;

public class BlockMetalDecoration1 extends IELadderBlock<BlockTypes_MetalDecoration1>
{
    public BlockMetalDecoration1() {
        super("metal_decoration1", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalDecoration1.class), ItemBlockIEBase.class, new Object[] { BlockFence.field_176526_a, BlockFence.field_176527_M, BlockFence.field_176528_N, BlockFence.field_176525_b });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setBlockLayer(BlockRenderLayer.CUTOUT_MIPPED);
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
            return "steel_fence";
        }
        if (meta == 4 && !itemBlock) {
            return "aluminum_fence";
        }
        return null;
    }
    
    public boolean canBeConnectedTo(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final int meta = this.func_176201_c(world.func_180495_p(pos));
        if (meta == BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta() || meta == BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()) {
            final IBlockState connector = world.func_180495_p(pos.func_177972_a(facing));
            return connector.func_177230_c() instanceof BlockMetalDecoration1 && this.func_176201_c(connector) == meta;
        }
        return super.canBeConnectedTo(world, pos, facing);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta() || meta == BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()) {
            return (side != EnumFacing.UP && side != EnumFacing.DOWN) ? BlockFaceShape.MIDDLE_POLE : BlockFaceShape.CENTER;
        }
        return BlockFaceShape.SOLID;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return ((BlockTypes_MetalDecoration1)state.func_177229_b((IProperty)this.property)).isScaffold() || super.isSideSolid(state, world, pos, side);
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (((BlockTypes_MetalDecoration1)state.func_177229_b((IProperty)this.property)).isScaffold()) {
            final IBlockState state2 = world.func_180495_p(pos.func_177972_a(side));
            if (this.equals(state2.func_177230_c())) {
                return this.func_176201_c(state2) != meta;
            }
        }
        return super.func_176225_a(state, world, pos, side);
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        if (this.func_176201_c(state) == BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta() || this.func_176201_c(state) == BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()) {
            for (final EnumFacing f : EnumFacing.field_176754_o) {
                state = state.func_177226_a((IProperty)((f == EnumFacing.NORTH) ? BlockFence.field_176526_a : ((f == EnumFacing.SOUTH) ? BlockFence.field_176527_M : ((f == EnumFacing.WEST) ? BlockFence.field_176528_N : BlockFence.field_176525_b))), (Comparable)Utils.canFenceConnectTo(world, pos, f, this.field_149764_J));
            }
        }
        return state;
    }
    
    public void func_185477_a(IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        state = state.func_185899_b((IBlockAccess)worldIn, pos);
        final int meta = this.func_176201_c(state);
        if (meta == BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta() || meta == BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()) {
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
        if (meta == BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta() || meta == BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()) {
            return new AxisAlignedBB(Utils.canFenceConnectTo(world, pos, EnumFacing.WEST, this.field_149764_J) ? 0.0 : 0.375, 0.0, Utils.canFenceConnectTo(world, pos, EnumFacing.NORTH, this.field_149764_J) ? 0.0 : 0.375, Utils.canFenceConnectTo(world, pos, EnumFacing.EAST, this.field_149764_J) ? 1.0 : 0.625, 1.0, Utils.canFenceConnectTo(world, pos, EnumFacing.SOUTH, this.field_149764_J) ? 1.0 : 0.625);
        }
        return super.func_185496_a(state, world, pos);
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return ((BlockTypes_MetalDecoration1)world.func_180495_p(pos).func_177229_b((IProperty)this.property)).getMeta() % 4 != 0;
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public PathNodeType getAiPathNodeType(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        switch ((BlockTypes_MetalDecoration1)state.func_177229_b((IProperty)this.property)) {
            case STEEL_FENCE:
            case ALUMINUM_FENCE: {
                return PathNodeType.FENCE;
            }
            default: {
                return super.getAiPathNodeType(state, world, pos);
            }
        }
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BlockTypes_MetalDecoration1 type = (BlockTypes_MetalDecoration1)state.func_177229_b((IProperty)this.property);
        return type == BlockTypes_MetalDecoration1.STEEL_FENCE || type == BlockTypes_MetalDecoration1.ALUMINUM_FENCE || super.canPlaceTorchOnTop(state, world, pos);
    }
}
