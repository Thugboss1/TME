// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.util.math.AxisAlignedBB;
import com.zuxelus.zlib.blocks.FacingBlockSmall;

public class HowlerAlarm extends FacingBlockSmall
{
    protected static final AxisAlignedBB AABB_DOWN;
    protected static final AxisAlignedBB AABB_UP;
    protected static final AxisAlignedBB AABB_NORTH;
    protected static final AxisAlignedBB AABB_SOUTH;
    protected static final AxisAlignedBB AABB_WEST;
    protected static final AxisAlignedBB AABB_EAST;
    
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityHowlerAlarm();
    }
    
    @Override
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (this.checkForDrop(world, pos, state) && !FacingBlockSmall.canPlaceBlock(world, pos, ((EnumFacing)state.func_177229_b((IProperty)HowlerAlarm.field_176387_N)).func_176734_d())) {
            this.func_176226_b(world, pos, state, 0);
            world.func_175698_g(pos);
        }
        else if (!world.field_72995_K) {
            world.func_184138_a(pos, state, state, 2);
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((EnumFacing)state.func_177229_b((IProperty)HowlerAlarm.field_176387_N)) {
            case EAST: {
                return HowlerAlarm.AABB_EAST;
            }
            case WEST: {
                return HowlerAlarm.AABB_WEST;
            }
            case SOUTH: {
                return HowlerAlarm.AABB_SOUTH;
            }
            default: {
                return HowlerAlarm.AABB_NORTH;
            }
            case UP: {
                return HowlerAlarm.AABB_UP;
            }
            case DOWN: {
                return HowlerAlarm.AABB_DOWN;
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
        return 2;
    }
    
    static {
        AABB_DOWN = new AxisAlignedBB(0.125, 0.5625, 0.125, 0.875, 1.0, 0.875);
        AABB_UP = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.4375, 0.875);
        AABB_NORTH = new AxisAlignedBB(0.125, 0.125, 0.5625, 0.875, 0.875, 1.0);
        AABB_SOUTH = new AxisAlignedBB(0.125, 0.125, 0.0, 0.875, 0.875, 0.4375);
        AABB_WEST = new AxisAlignedBB(0.5625, 0.125, 0.125, 1.0, 0.875, 0.875);
        AABB_EAST = new AxisAlignedBB(0.0, 0.125, 0.125, 0.4375, 0.875, 0.875);
    }
}
