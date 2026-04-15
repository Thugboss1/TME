// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.util.math.AxisAlignedBB;
import com.zuxelus.zlib.blocks.FacingBlockSmall;

public class TimerBlock extends FacingBlockSmall
{
    protected static final AxisAlignedBB AABB_DOWN;
    protected static final AxisAlignedBB AABB_UP;
    protected static final AxisAlignedBB AABB_NORTH;
    protected static final AxisAlignedBB AABB_SOUTH;
    protected static final AxisAlignedBB AABB_WEST;
    protected static final AxisAlignedBB AABB_EAST;
    
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityTimer();
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = blockAccess.func_175625_s(pos);
        if (!(te instanceof TileEntityTimer)) {
            return 0;
        }
        if (side == state.func_177229_b((IProperty)TimerBlock.field_176387_N) || side == ((TileEntityTimer)te).getRotation().func_176734_d()) {
            return 0;
        }
        return ((TileEntityTimer)te).getPowered() ? 15 : 0;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)TimerBlock.field_176387_N)) {
            case EAST: {
                return TimerBlock.AABB_EAST;
            }
            case WEST: {
                return TimerBlock.AABB_WEST;
            }
            case SOUTH: {
                return TimerBlock.AABB_SOUTH;
            }
            default: {
                return TimerBlock.AABB_NORTH;
            }
            case UP: {
                return TimerBlock.AABB_UP;
            }
            case DOWN: {
                return TimerBlock.AABB_DOWN;
            }
        }
    }
    
    @Override
    protected int getBlockGuiId() {
        return 17;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @Override
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block fromBlock, final BlockPos fromPos) {
        super.func_189540_a(state, world, pos, fromBlock, fromPos);
        if (!world.field_72995_K) {
            final TileEntity be = world.func_175625_s(pos);
            if (be instanceof TileEntityTimer) {
                ((TileEntityTimer)be).onNeighborChange();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_190946_v(final IBlockState state) {
        return true;
    }
    
    static {
        AABB_DOWN = new AxisAlignedBB(0.0625, 0.5625, 0.0625, 0.9375, 1.0, 0.9375);
        AABB_UP = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.4375, 0.9375);
        AABB_NORTH = new AxisAlignedBB(0.0625, 0.0625, 0.5625, 0.9375, 0.9375, 1.0);
        AABB_SOUTH = new AxisAlignedBB(0.0625, 0.0625, 0.0, 0.9375, 0.9375, 0.4375);
        AABB_WEST = new AxisAlignedBB(0.5625, 0.0625, 0.0625, 1.0, 0.9375, 0.9375);
        AABB_EAST = new AxisAlignedBB(0.0, 0.0625, 0.0625, 0.4375, 0.9375, 0.9375);
    }
}
