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
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverHowlerAlarm extends DriverSidedTileEntity
{
    public static final String NAME = "howler_alarm";
    
    public Class<?> getTileEntityClass() {
        return TileEntityHowlerAlarm.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        return (ManagedEnvironment)new Environment((TileEntityHowlerAlarm)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityHowlerAlarm> implements NamedBlock
    {
        public Environment(final TileEntityHowlerAlarm tileentity) {
            super((Object)tileentity, "howler_alarm");
        }
        
        public String preferredName() {
            return "howler_alarm";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():string -- Get sound name.")
        public Object[] getSoundName(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityHowlerAlarm)this.tileEntity).getSoundName() };
        }
        
        @Callback(doc = "function():number -- Get range.")
        public Object[] getRange(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityHowlerAlarm)this.tileEntity).getRange() };
        }
    }
}
