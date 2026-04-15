// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.util.math.AxisAlignedBB;
import com.zuxelus.zlib.blocks.FacingBlockSmall;

public class ThermalMonitor extends FacingBlockSmall
{
    protected static final AxisAlignedBB AABB_DOWN;
    protected static final AxisAlignedBB AABB_UP;
    protected static final AxisAlignedBB AABB_NORTH;
    protected static final AxisAlignedBB AABB_SOUTH;
    protected static final AxisAlignedBB AABB_WEST;
    protected static final AxisAlignedBB AABB_EAST;
    
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityThermalMonitor();
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = blockAccess.func_175625_s(pos);
        if (!(te instanceof TileEntityThermalMonitor)) {
            return 0;
        }
        return ((TileEntityThermalMonitor)te).getPowered() ? ((side != state.func_177229_b((IProperty)ThermalMonitor.field_176387_N)) ? 15 : 0) : 0;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)ThermalMonitor.field_176387_N);
        switch (enumfacing) {
            case EAST: {
                return ThermalMonitor.AABB_EAST;
            }
            case WEST: {
                return ThermalMonitor.AABB_WEST;
            }
            case SOUTH: {
                return ThermalMonitor.AABB_SOUTH;
            }
            default: {
                return ThermalMonitor.AABB_NORTH;
            }
            case UP: {
                return ThermalMonitor.AABB_UP;
            }
            case DOWN: {
                return ThermalMonitor.AABB_DOWN;
            }
        }
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (CrossModLoader.getCrossMod("ic2").isWrench(player.func_184586_b(hand))) {
            return true;
        }
        if (world.field_72995_K) {
            player.openGui((Object)EnergyControl.instance, this.getBlockGuiId(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    @Override
    protected int getBlockGuiId() {
        return 0;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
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
