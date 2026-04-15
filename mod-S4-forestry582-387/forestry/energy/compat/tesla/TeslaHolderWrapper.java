// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.tesla;

import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaHolder;

@Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaHolder", modid = "tesla")
public class TeslaHolderWrapper implements ITeslaHolder
{
    private final EnergyManager energyManager;
    
    public TeslaHolderWrapper(final EnergyManager energyManager) {
        this.energyManager = energyManager;
    }
    
    @Optional.Method(modid = "tesla")
    public long getStoredPower() {
        return this.energyManager.getEnergyStored();
    }
    
    @Optional.Method(modid = "tesla")
    public long getCapacity() {
        return this.energyManager.getMaxEnergyStored();
    }
}
