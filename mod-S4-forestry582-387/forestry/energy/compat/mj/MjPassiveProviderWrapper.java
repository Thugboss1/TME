// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.mj;

import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjPassiveProvider;

@Optional.Interface(iface = "buildcraft.api.mj.IMjPassiveProvider", modid = "buildcraftlib")
public class MjPassiveProviderWrapper extends MjConnectorWrapper implements IMjPassiveProvider
{
    public MjPassiveProviderWrapper(final EnergyManager energyManager) {
        super(energyManager);
    }
    
    public long extractPower(final long min, final long max, final boolean simulate) {
        final int max2 = MjHelper.microToRf(max);
        final int actualMin = this.energyManager.extractEnergy(max2, true);
        if (actualMin < min) {
            return 0L;
        }
        return MjHelper.rfToMicro(this.energyManager.extractEnergy(max2, simulate));
    }
}
