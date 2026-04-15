// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityExcavator;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class ExcavatorDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos pos, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(pos);
        if (te instanceof TileEntityExcavator) {
            final TileEntityExcavator exc = (TileEntityExcavator)te;
            final TileEntityExcavator master = ((TileEntityMultiblockPart<TileEntityExcavator>)exc).master();
            if (master != null && exc.isRedstonePos()) {
                return (ManagedEnvironment)new ExcavatorEnvironment(w, master.func_174877_v());
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityExcavator.class;
    }
    
    public class ExcavatorEnvironment extends ManagedEnvMultiblock<TileEntityExcavator>
    {
        public ExcavatorEnvironment(final World w, final BlockPos pos) {
            super(w, pos, TileEntityExcavator.class);
        }
        
        @Callback(doc = "function():number -- get energy storage capacity")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback(doc = "function():number -- get currently stored energy")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback(doc = "function():boolean -- get whether the excavator is currently running")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().active };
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
            return "ie_excavator";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
