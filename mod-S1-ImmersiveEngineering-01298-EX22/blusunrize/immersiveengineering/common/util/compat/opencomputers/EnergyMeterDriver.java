// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Node;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityEnergyMeter;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class EnergyMeterDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityEnergyMeter && ((TileEntityEnergyMeter)te).lower) {
            return (ManagedEnvironment)new EnergyMeterEnvironment(w, bp);
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityEnergyMeter.class;
    }
    
    public class EnergyMeterEnvironment extends ManagedEnvironmentIE<TileEntityEnergyMeter>
    {
        public EnergyMeterEnvironment(final World w, final BlockPos bp) {
            super(w, bp, TileEntityEnergyMeter.class);
        }
        
        public String preferredName() {
            return "ie_current_transformer";
        }
        
        public int priority() {
            return 1000;
        }
        
        public void onConnect(final Node node) {
        }
        
        public void onDisconnect(final Node node) {
        }
        
        @Callback(doc = "function():int -- returns the average amount of energy transferred during the last 20 ticks")
        public Object[] getAvgEnergy(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().getAveragePower() };
        }
    }
}
