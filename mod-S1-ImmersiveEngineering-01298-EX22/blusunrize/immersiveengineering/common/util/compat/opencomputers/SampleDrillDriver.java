// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import net.minecraft.item.ItemStack;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySampleDrill;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class SampleDrillDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntitySampleDrill) {
            final TileEntitySampleDrill drill = (TileEntitySampleDrill)te;
            if (drill.dummy == 0) {
                return (ManagedEnvironment)new SampleDrillEnvironment(w, bp);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntitySampleDrill.class;
    }
    
    public class SampleDrillEnvironment extends ManagedEnvironmentIE<TileEntitySampleDrill>
    {
        public SampleDrillEnvironment(final World w, final BlockPos bp) {
            super(w, bp, TileEntitySampleDrill.class);
        }
        
        public String preferredName() {
            return "ie_sample_drill";
        }
        
        public int priority() {
            return 1000;
        }
        
        @Callback
        public Object[] getSampleProgress(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().getSampleProgress() };
        }
        
        @Callback
        public Object[] isSamplingFinished(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().isSamplingFinished() };
        }
        
        @Callback
        public Object[] getVeinUnlocalizedName(final Context context, final Arguments args) {
            final TileEntitySampleDrill te = this.getTileEntity();
            if (te.isSamplingFinished()) {
                return new Object[] { te.getVein() };
            }
            return new Object[0];
        }
        
        @Callback
        public Object[] getVeinLocalizedName(final Context context, final Arguments args) {
            final TileEntitySampleDrill te = this.getTileEntity();
            if (te.isSamplingFinished()) {
                return new Object[] { te.getVeinLocalizedName() };
            }
            return new Object[0];
        }
        
        @Callback
        public Object[] getVeinIntegrity(final Context context, final Arguments args) {
            final TileEntitySampleDrill te = this.getTileEntity();
            if (te.isSamplingFinished()) {
                return new Object[] { te.getVeinIntegrity() };
            }
            return new Object[0];
        }
        
        @Callback
        public Object[] getVeinExpectedYield(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().getExpectedVeinYield() };
        }
        
        @Callback
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback
        public Object[] reset(final Context context, final Arguments args) {
            final TileEntitySampleDrill d = this.getTileEntity();
            d.process = 0;
            d.active = true;
            d.sample = ItemStack.field_190927_a;
            return new Object[0];
        }
    }
}
