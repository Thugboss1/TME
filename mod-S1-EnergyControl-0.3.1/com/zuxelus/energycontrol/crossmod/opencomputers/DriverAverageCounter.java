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
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverAverageCounter extends DriverSidedTileEntity
{
    public static final String NAME = "average_counter";
    
    public Class<?> getTileEntityClass() {
        return TileEntityAverageCounter.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        return (ManagedEnvironment)new Environment((TileEntityAverageCounter)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityAverageCounter> implements NamedBlock
    {
        public Environment(final TileEntityAverageCounter tileentity) {
            super((Object)tileentity, "average_counter");
        }
        
        public String preferredName() {
            return "average_counter";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():number -- Get current average period (in seconds).")
        public Object[] getPeriod(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAverageCounter)this.tileEntity).period };
        }
        
        @Callback(doc = "function():number -- Get average value.")
        public Object[] getAverage(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAverageCounter)this.tileEntity).getClientAverage() };
        }
    }
}
