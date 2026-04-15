// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraft.util.EnumBlockRenderType;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanel;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;

public class HoloPanel extends FacingHorizontalActiveEC
{
    protected static final AxisAlignedBB AABB_NORTH;
    protected static final AxisAlignedBB AABB_WEST;
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    protected TileEntityFacing createTileEntity(final int meta) {
        return new TileEntityHoloPanel();
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP && this.func_176196_c(world, pos);
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos.func_177977_b());
        return state.func_185896_q() || (state.func_193401_d((IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP) == BlockFaceShape.SOLID && super.func_176196_c(world, pos) && super.func_176196_c(world, pos.func_177984_a()));
    }
    
    @Override
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return super.func_180642_a(world, pos, facing, hitZ, hitZ, hitZ, meta, placer).func_177226_a((IProperty)HoloPanel.ACTIVE, (Comparable)world.func_175640_z(pos));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (!this.func_176196_c(world, pos)) {
            this.func_176226_b(world, pos, state, 0);
            world.func_175698_g(pos);
        }
        else if (!world.field_72995_K) {
            final TileEntity te = world.func_175625_s(pos);
            if (!(te instanceof TileEntityInfoPanel)) {
                return;
            }
            ((TileEntityInfoPanel)te).updateBlockState(state);
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        world.func_180501_a(pos, state.func_177231_a((IProperty)HoloPanel.ACTIVE), 2);
        final TileEntity be = world.func_175625_s(pos);
        if (be instanceof TileEntityInfoPanel) {
            ((TileEntityInfoPanel)be).updateExtenders(true);
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)HoloPanel.field_185512_D)) {
            case WEST:
            case EAST: {
                return HoloPanel.AABB_WEST;
            }
            default: {
                return HoloPanel.AABB_NORTH;
            }
        }
    }
    
    @Override
    protected int getBlockGuiId() {
        return 18;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    static {
        AABB_NORTH = new AxisAlignedBB(0.0, 0.0, 0.25, 1.0, 0.0625, 0.75);
        AABB_WEST = new AxisAlignedBB(0.25, 0.0, 0.0, 0.75, 0.0625, 1.0);
    }
}
