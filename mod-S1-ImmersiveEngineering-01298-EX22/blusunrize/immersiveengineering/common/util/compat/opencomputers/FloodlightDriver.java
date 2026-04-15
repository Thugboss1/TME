// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Node;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFloodlight;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class FloodlightDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityFloodlight) {
            return (ManagedEnvironment)new FermenterEnvironment(w, bp);
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityFloodlight.class;
    }
    
    public class FermenterEnvironment extends ManagedEnvironmentIE<TileEntityFloodlight>
    {
        public FermenterEnvironment(final World w, final BlockPos bp) {
            super(w, bp, TileEntityFloodlight.class);
        }
        
        public String preferredName() {
            return "ie_floodlight";
        }
        
        public int priority() {
            return 1000;
        }
        
        public void onConnect(final Node node) {
            final TileEntityFloodlight tileEntityFloodlight;
            final TileEntityFloodlight te = tileEntityFloodlight = this.getTileEntity();
            ++tileEntityFloodlight.controllingComputers;
            te.computerOn = true;
        }
        
        public void onDisconnect(final Node node) {
            final TileEntityFloodlight te = this.getTileEntity();
            if (te != null) {
                final TileEntityFloodlight tileEntityFloodlight = te;
                --tileEntityFloodlight.controllingComputers;
            }
        }
        
        @Callback(doc = "function():int -- gets the maximum amount of energy stored")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { 80 };
        }
        
        @Callback(doc = "function():int -- gets the amount of energy stored")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage };
        }
        
        @Callback(doc = "function(up:boolean) -- turns the floodlight")
        public Object[] turnAroundXZ(final Context context, final Arguments args) {
            final boolean up = args.checkBoolean(0);
            this.getTileEntity().turnX(up, true);
            return null;
        }
        
        @Callback(doc = "function(direction:boolean) -- turns the floodlight")
        public Object[] turnAroundY(final Context context, final Arguments args) {
            final boolean dir = args.checkBoolean(0);
            this.getTileEntity().turnY(dir, true);
            return null;
        }
        
        @Callback(doc = "function():boolean -- checks whether the floodlight can turn again yet")
        public Object[] canTurn(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().canComputerTurn() };
        }
        
        @Callback(doc = "function(on:boolean) -- turns the floodlight on and off")
        public Object[] setEnabled(final Context context, final Arguments args) {
            this.getTileEntity().computerOn = args.checkBoolean(0);
            return null;
        }
        
        @Callback(doc = "function():boolean -- checks whether the floodlight is on")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().active };
        }
        
        @Callback(direct = false, doc = "function():nil -- waits until the floodlightn can turn again")
        public Object[] waitForCooldown(final Context context, final Arguments args) {
            final TileEntityFloodlight te = this.getTileEntity();
            if (te.turnCooldown > 0) {
                context.pause((double)(te.turnCooldown / 20.0f));
            }
            return null;
        }
    }
}
