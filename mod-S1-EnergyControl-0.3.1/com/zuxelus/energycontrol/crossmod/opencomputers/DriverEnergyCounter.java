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
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverEnergyCounter extends DriverSidedTileEntity
{
    public static final String NAME = "energy_counter";
    
    public Class<?> getTileEntityClass() {
        return TileEntityEnergyCounter.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        return (ManagedEnvironment)new Environment((TileEntityEnergyCounter)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityEnergyCounter> implements NamedBlock
    {
        public Environment(final TileEntityEnergyCounter tileentity) {
            super((Object)tileentity, "energy_counter");
        }
        
        public String preferredName() {
            return "energy_counter";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():double -- Get counter.")
        public Object[] getCount(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityEnergyCounter)this.tileEntity).counter };
        }
        
        @Callback(doc = "function():double -- Reset counter.")
        public Object[] reset(final Context context, final Arguments args) {
            ((TileEntityEnergyCounter)this.tileEntity).counter = 0.0;
            return null;
        }
    }
}
