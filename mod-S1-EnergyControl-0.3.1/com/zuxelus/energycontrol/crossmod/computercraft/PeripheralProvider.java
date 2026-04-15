// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.computercraft;

import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import dan200.computercraft.api.peripheral.IPeripheral;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import dan200.computercraft.api.peripheral.IPeripheralProvider;

public class PeripheralProvider implements IPeripheralProvider
{
    public IPeripheral getPeripheral(final World world, final BlockPos pos, final EnumFacing side) {
        if (world == null) {
            return null;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te == null) {
            return null;
        }
        if (te instanceof TileEntityAdvancedInfoPanel) {
            return (IPeripheral)new AdvancedInfoPanelPeripheral((TileEntityAdvancedInfoPanel)te);
        }
        if (te instanceof TileEntityInfoPanel) {
            return (IPeripheral)new InfoPanelPeripheral((TileEntityInfoPanel)te);
        }
        return null;
    }
}
