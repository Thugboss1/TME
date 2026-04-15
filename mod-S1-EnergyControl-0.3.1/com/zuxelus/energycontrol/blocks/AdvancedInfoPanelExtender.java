// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanelExtender;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanelExtender;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class AdvancedInfoPanelExtender extends InfoPanelExtender
{
    @Override
    public TileEntity func_149915_a(final World world, final int meta) {
        final TileEntityAdvancedInfoPanelExtender te = new TileEntityAdvancedInfoPanelExtender();
        te.setFacing(meta);
        return te;
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (CrossModLoader.getCrossMod("ic2").isWrench(player.func_184586_b(hand))) {
            return true;
        }
        if (world.field_72995_K) {
            return true;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityInfoPanelExtender)) {
            return true;
        }
        final TileEntityInfoPanel panel = ((TileEntityInfoPanelExtender)te).getCore();
        if (panel instanceof TileEntityAdvancedInfoPanel) {
            player.openGui((Object)EnergyControl.instance, 9, world, panel.func_174877_v().func_177958_n(), panel.func_174877_v().func_177956_o(), panel.func_174877_v().func_177952_p());
        }
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity te = source.func_175625_s(pos);
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)AdvancedInfoPanelExtender.field_176387_N);
        if (!(te instanceof TileEntityAdvancedInfoPanelExtender) || enumfacing == null) {
            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        }
        switch (enumfacing) {
            case EAST: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625 * ((TileEntityAdvancedInfoPanelExtender)te).getThickness(), 1.0, 1.0);
            }
            case WEST: {
                return new AxisAlignedBB(1.0 - 0.0625 * ((TileEntityAdvancedInfoPanelExtender)te).getThickness(), 0.0, 0.0, 1.0, 1.0, 1.0);
            }
            case SOUTH: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625 * ((TileEntityAdvancedInfoPanelExtender)te).getThickness());
            }
            case NORTH: {
                return new AxisAlignedBB(0.0, 0.0, 1.0 - 0.0625 * ((TileEntityAdvancedInfoPanelExtender)te).getThickness(), 1.0, 1.0, 1.0);
            }
            case UP: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625 * ((TileEntityAdvancedInfoPanelExtender)te).getThickness(), 1.0);
            }
            case DOWN: {
                return new AxisAlignedBB(0.0, 1.0 - 0.0625 * ((TileEntityAdvancedInfoPanelExtender)te).getThickness(), 0.0, 1.0, 1.0, 1.0);
            }
            default: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
            }
        }
    }
}
