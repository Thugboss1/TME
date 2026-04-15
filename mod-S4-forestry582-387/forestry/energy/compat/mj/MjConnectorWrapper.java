// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.mj;

import javax.annotation.Nonnull;
import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjConnector;

@Optional.Interface(iface = "buildcraft.api.mj.IMjConnector", modid = "buildcraftlib")
public class MjConnectorWrapper implements IMjConnector
{
    protected final EnergyManager energyManager;
    
    public MjConnectorWrapper(final EnergyManager energyManager) {
        this.energyManager = energyManager;
    }
    
    public boolean canConnect(@Nonnull final IMjConnector other) {
        return true;
    }
}
