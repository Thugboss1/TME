// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.mj;

import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjReceiver;

@Optional.Interface(iface = "buildcraft.api.mj.IMjReceiver", modid = "buildcraftlib")
public class MjReceiverWrapper extends MjConnectorWrapper implements IMjReceiver
{
    public MjReceiverWrapper(final EnergyManager energyManager) {
        super(energyManager);
    }
    
    public long getPowerRequested() {
        return MjHelper.rfToMicro(Math.min(this.energyManager.getMaxEnergyReceived(), this.energyManager.getMaxEnergyStored() - this.energyManager.getEnergyStored()));
    }
    
    public long receivePower(final long microJoules, final boolean simulate) {
        return microJoules - MjHelper.rfToMicro(this.energyManager.receiveEnergy(MjHelper.microToRf(microJoules), simulate));
    }
}
