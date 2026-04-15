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
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverAFSU extends DriverSidedTileEntity
{
    public static final String NAME = "afsu";
    
    public Class<?> getTileEntityClass() {
        return TileEntityAFSU.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        return (ManagedEnvironment)new Environment((TileEntityAFSU)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityAFSU> implements NamedBlock
    {
        public Environment(final TileEntityAFSU tileentity) {
            super((Object)tileentity, "afsu");
        }
        
        public String preferredName() {
            return "afsu";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():double -- Get capacity.")
        public Object[] getCapacity(final Context context, final Arguments args) {
            final Object[] array = { null };
            final int n = 0;
            final TileEntityAFSU tileEntityAFSU = (TileEntityAFSU)this.tileEntity;
            array[n] = 400000000;
            return array;
        }
        
        @Callback(doc = "function():double -- Get energy.")
        public Object[] getEnergy(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAFSU)this.tileEntity).getEnergy() };
        }
        
        @Callback(doc = "function():double -- Get sink tier.")
        public Object[] getSinkTier(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAFSU)this.tileEntity).getSinkTier() };
        }
        
        @Callback(doc = "function():double -- Get source tier.")
        public Object[] getSourceTier(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAFSU)this.tileEntity).getSourceTier() };
        }
    }
}
