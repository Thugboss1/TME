// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.opencomputers;

import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.integration.ManagedTileEntityEnvironment;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverThermalMonitor extends DriverSidedTileEntity
{
    public static final String NAME = "thermal_monitor";
    
    public Class<?> getTileEntityClass() {
        return TileEntityThermalMonitor.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        return (ManagedEnvironment)new Environment((TileEntityThermalMonitor)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityThermalMonitor> implements NamedBlock
    {
        public Environment(final TileEntityThermalMonitor tileentity) {
            super((Object)tileentity, "thermal_monitor");
        }
        
        public String preferredName() {
            return "thermal_monitor";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():number -- Get status.")
        public Object[] getStatus(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityThermalMonitor)this.tileEntity).getStatus() };
        }
        
        @Callback(doc = "function():number -- Get reactor heat level.")
        public Object[] getHeatLevel(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityThermalMonitor)this.tileEntity).getHeatLevel() };
        }
        
        @Callback(doc = "function(number) -- Set reactor heat level.")
        public Object[] setHeatLevel(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value > 0 && value < 1000000) {
                ((TileEntityThermalMonitor)this.tileEntity).setHeatLevel(value);
            }
            return null;
        }
    }
}
