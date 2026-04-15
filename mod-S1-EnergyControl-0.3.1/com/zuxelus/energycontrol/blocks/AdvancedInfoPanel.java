// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.Screen;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class AdvancedInfoPanel extends InfoPanel
{
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityAdvancedInfoPanel();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity tile = source.func_175625_s(pos);
        if (!(tile instanceof TileEntityAdvancedInfoPanel)) {
            return super.func_185496_a(state, source, pos);
        }
        final TileEntityAdvancedInfoPanel te = (TileEntityAdvancedInfoPanel)tile;
        final Screen screen = te.getScreen();
        if (screen == null) {
            return super.func_185496_a(state, source, pos);
        }
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)AdvancedInfoPanel.field_176387_N);
        if (!(te instanceof TileEntityAdvancedInfoPanel) || enumfacing == null) {
            return super.func_185496_a(state, source, pos);
        }
        switch (enumfacing) {
            case EAST: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625 * te.thickness, 1.0, 1.0);
            }
            case WEST: {
                return new AxisAlignedBB(1.0 - 0.0625 * te.thickness, 0.0, 0.0, 1.0, 1.0, 1.0);
            }
            case SOUTH: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625 * te.thickness);
            }
            case NORTH: {
                return new AxisAlignedBB(0.0, 0.0, 1.0 - 0.0625 * te.thickness, 1.0, 1.0, 1.0);
            }
            case UP: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625 * te.thickness, 1.0);
            }
            case DOWN: {
                return new AxisAlignedBB(0.0, 1.0 - 0.0625 * te.thickness, 0.0, 1.0, 1.0, 1.0);
            }
            default: {
                return super.func_185496_a(state, source, pos);
            }
        }
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (CrossModLoader.getCrossMod("ic2").isWrench(player.func_184586_b(hand))) {
            return true;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityInfoPanel)) {
            return true;
        }
        if (!world.field_72995_K && EnergyControl.altPressed.get(player) && ((TileEntityInfoPanel)te).getFacing() == facing && ((TileEntityInfoPanel)te).runTouchAction(player.func_184586_b(hand), pos, hitX, hitY, hitZ)) {
            return true;
        }
        if (!world.field_72995_K) {
            player.openGui((Object)EnergyControl.instance, 9, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
}
