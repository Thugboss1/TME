// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import li.cil.oc.api.machine.Callback;
import blusunrize.immersiveengineering.common.Config;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Node;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class TeslaCoilDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityTeslaCoil && !((TileEntityTeslaCoil)te).isDummy()) {
            return (ManagedEnvironment)new EnergyMeterEnvironment(w, bp);
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityTeslaCoil.class;
    }
    
    public class EnergyMeterEnvironment extends ManagedEnvironmentIE<TileEntityTeslaCoil>
    {
        public EnergyMeterEnvironment(final World w, final BlockPos bp) {
            super(w, bp, TileEntityTeslaCoil.class);
        }
        
        public String preferredName() {
            return "ie_tesla_coil";
        }
        
        public int priority() {
            return 1000;
        }
        
        public void onConnect(final Node node) {
        }
        
        public void onDisconnect(final Node node) {
        }
        
        @Callback(doc = "function():boolean -- checks whether the coil is active")
        public Object[] isActive(final Context context, final Arguments args) {
            final TileEntityTeslaCoil te = this.getTileEntity();
            int energyDrain = Config.IEConfig.Machines.teslacoil_consumption;
            if (te.lowPower) {
                energyDrain /= 2;
            }
            return new Object[] { te.canRun(energyDrain) };
        }
        
        @Callback(doc = "function():boolean -- checks whether the coil is active")
        public Object[] setRSMode(final Context context, final Arguments args) {
            this.getTileEntity().redstoneControlInverted = args.checkBoolean(0);
            return null;
        }
        
        @Callback(doc = "function():boolean -- checks whether the coil is active")
        public Object[] setPowerMode(final Context context, final Arguments args) {
            final TileEntityTeslaCoil te = this.getTileEntity();
            int energyDrain = Config.IEConfig.Machines.teslacoil_consumption;
            if (te.lowPower) {
                energyDrain /= 2;
            }
            if (te.canRun(energyDrain)) {
                throw new IllegalArgumentException("Can't switch power mode on an active coil");
            }
            te.lowPower = !args.checkBoolean(0);
            return null;
        }
    }
}
