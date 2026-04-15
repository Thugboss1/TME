// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import buildcraft.api.mj.IMjReceiver;
import buildcraft.api.mj.MjAPI;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.xalcon.energyconverters.common.energy.IEnergyBridgeOutputAccessProvider;
import net.xalcon.energyconverters.common.energy.BuildcraftProductionHandler;
import net.minecraft.util.ITickable;

public class TileEntityProducerMj extends TileEntityEnergyConvertersProducer implements ITickable
{
    private BuildcraftProductionHandler productionHandler;
    
    public TileEntityProducerMj() {
        this.productionHandler = new BuildcraftProductionHandler(this);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == MjAPI.CAP_CONNECTOR || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == MjAPI.CAP_CONNECTOR) ? MjAPI.CAP_CONNECTOR.cast((Object)this.productionHandler) : super.getCapability((Capability)capability, facing));
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final BlockPos pos = this.field_174879_c.func_177972_a(facing);
            final TileEntity te = this.func_145831_w().func_175625_s(pos);
            if (te != null) {
                if (te.hasCapability(MjAPI.CAP_RECEIVER, facing.func_176734_d())) {
                    final IMjReceiver receiver = (IMjReceiver)te.getCapability(MjAPI.CAP_RECEIVER, facing.func_176734_d());
                    if (receiver != null && receiver.canReceive()) {
                        final long requested = receiver.getPowerRequested();
                        if (requested > 0L) {
                            final long availableMj = (long)Math.min(this.getBridgeEnergyStored() / EnergyConvertersConfig.mjConversion * MjAPI.MJ, (double)requested);
                            final long usedMj = availableMj - receiver.receivePower(availableMj, false);
                            this.retrieveEnergyFromBridge(usedMj / (double)MjAPI.MJ * EnergyConvertersConfig.mjConversion, false);
                        }
                    }
                }
            }
        }
    }
}
