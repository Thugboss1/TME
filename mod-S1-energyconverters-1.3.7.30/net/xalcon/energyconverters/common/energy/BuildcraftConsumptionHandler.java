// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

import javax.annotation.Nonnull;
import buildcraft.api.mj.IMjConnector;
import buildcraft.api.mj.MjAPI;
import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjReceiver;

@Optional.Interface(iface = "buildcraft.api.mj.IMjReceiver", modid = "buildcraftcore")
public class BuildcraftConsumptionHandler implements IMjReceiver
{
    private static final long requestPower;
    private IEnergyBridgeInputAccessProvider energyBridge;
    
    public BuildcraftConsumptionHandler(final IEnergyBridgeInputAccessProvider energyBridge) {
        this.energyBridge = energyBridge;
    }
    
    public long getPowerRequested() {
        final double free = this.energyBridge.getBridgeEnergyStoredMax() - this.energyBridge.getBridgeEnergyStored();
        final long requested = (long)(free / EnergyConvertersConfig.mjConversion) * MjAPI.MJ;
        return requested;
    }
    
    public long receivePower(final long microJoules, final boolean simulate) {
        final double availablePowerFe = microJoules / (double)MjAPI.MJ * EnergyConvertersConfig.mjConversion;
        final double usedFe = this.energyBridge.addEnergyToBridge(availablePowerFe, simulate);
        final double usedMicroMj = usedFe * MjAPI.MJ / EnergyConvertersConfig.mjConversion;
        return (long)(microJoules - usedMicroMj);
    }
    
    public boolean canConnect(@Nonnull final IMjConnector other) {
        return true;
    }
    
    static {
        requestPower = 1000000L * MjAPI.MJ;
    }
}
