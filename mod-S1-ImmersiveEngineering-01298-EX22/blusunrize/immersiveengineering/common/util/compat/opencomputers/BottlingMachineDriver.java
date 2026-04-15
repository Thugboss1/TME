// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBottlingMachine;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class BottlingMachineDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityBottlingMachine) {
            final TileEntityBottlingMachine ref = (TileEntityBottlingMachine)te;
            final TileEntityBottlingMachine master = ((TileEntityMultiblockPart<TileEntityBottlingMachine>)ref).master();
            if (master != null && ref.isRedstonePos()) {
                return (ManagedEnvironment)new BottlingMachineEnvironment(w, master.func_174877_v(), TileEntityBottlingMachine.class);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityBottlingMachine.class;
    }
    
    public class BottlingMachineEnvironment extends ManagedEnvMultiblock<TileEntityBottlingMachine>
    {
        public BottlingMachineEnvironment(final World w, final BlockPos bp, final Class<? extends TileEntityIEBase> teClass) {
            super(w, bp, teClass);
        }
        
        @Callback(doc = "function():boolean -- checks whether the Bottling Machine is currently active")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().shouldRenderAsActive() };
        }
        
        @Callback(doc = "function():number -- get energy storage capacity")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback(doc = "function():number -- get currently stored energy")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback(doc = "function():table -- get tankinfo for fluid tank")
        public Object[] getTank(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().tanks[0].getInfo() };
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables computer control for the attached machine")
        public Object[] enableComputerControl(final Context context, final Arguments args) {
            return super.enableComputerControl(context, args);
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables the machine. Call \"enableComputerControl(true)\" before using this and disable computer control before removing the computer")
        public Object[] setEnabled(final Context context, final Arguments args) {
            return super.setEnabled(context, args);
        }
        
        public String preferredName() {
            return "ie_bottling_machine";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
