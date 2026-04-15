// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Node;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorMV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorHV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorCreative;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorLV;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class CapacitorDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityCapacitorLV) {
            String pre = "";
            if (te instanceof TileEntityCapacitorCreative) {
                pre = "creative";
            }
            else if (te instanceof TileEntityCapacitorHV) {
                pre = "hv";
            }
            else if (te instanceof TileEntityCapacitorMV) {
                pre = "mv";
            }
            else if (te instanceof TileEntityCapacitorLV) {
                pre = "lv";
            }
            return (ManagedEnvironment)new CapacitorEnvironment(w, bp, pre);
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityCapacitorLV.class;
    }
    
    public class CapacitorEnvironment extends ManagedEnvironmentIE<TileEntityCapacitorLV>
    {
        String prefix;
        
        public CapacitorEnvironment(final World w, final BlockPos bp, final String name) {
            super(w, bp, TileEntityCapacitorLV.class);
            this.prefix = name;
        }
        
        public String preferredName() {
            return "ie_" + this.prefix + "_capacitor";
        }
        
        public int priority() {
            return 1000;
        }
        
        public void onConnect(final Node node) {
        }
        
        public void onDisconnect(final Node node) {
        }
        
        @Callback(doc = "function():int -- returns the amount of energy that can be stored")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().getMaxEnergyStored(EnumFacing.UP) };
        }
        
        @Callback(doc = "function():int -- returns the amount of energy that can be stored")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().getEnergyStored(EnumFacing.DOWN) };
        }
    }
}
