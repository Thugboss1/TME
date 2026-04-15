// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.mj;

import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjReadable;

@Optional.Interface(iface = "buildcraft.api.mj.IMjReadable", modid = "buildcraftlib")
public class MjReadableWrapper extends MjConnectorWrapper implements IMjReadable
{
    public MjReadableWrapper(final EnergyManager energyManager) {
        super(energyManager);
    }
    
    public long getStored() {
        return MjHelper.rfToMicro(this.energyManager.getEnergyStored());
    }
    
    public long getCapacity() {
        return MjHelper.rfToMicro(this.energyManager.getMaxEnergyStored());
    }
}
