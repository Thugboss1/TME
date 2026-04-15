// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityDieselGenerator;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DieselGenDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing f) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityDieselGenerator) {
            final TileEntityDieselGenerator gen = (TileEntityDieselGenerator)te;
            final TileEntityDieselGenerator master = ((TileEntityMultiblockPart<TileEntityDieselGenerator>)gen).master();
            if (master != null && gen.isRedstonePos()) {
                return (ManagedEnvironment)new DieselEnvironment(w, master.func_174877_v());
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityDieselGenerator.class;
    }
    
    public class DieselEnvironment extends ManagedEnvMultiblock<TileEntityDieselGenerator>
    {
        public DieselEnvironment(final World w, final BlockPos bp) {
            super(w, bp, TileEntityDieselGenerator.class);
        }
        
        @Callback(doc = "function():boolean -- get whether the generator is currently producing energy")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().active };
        }
        
        @Callback(doc = "function():table -- get information about the internal fuel tank")
        public Object[] getTankInfo(final Context context, final Arguments args) {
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
            return "ie_diesel_generator";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
