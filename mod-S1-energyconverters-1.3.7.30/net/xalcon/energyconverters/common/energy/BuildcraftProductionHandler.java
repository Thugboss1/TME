// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjConnector;

@Optional.Interface(iface = "buildcraft.api.mj.IMjConnector", modid = "buildcraftcore")
public class BuildcraftProductionHandler implements IMjConnector
{
    private IEnergyBridgeOutputAccessProvider energyBridge;
    
    public BuildcraftProductionHandler(final IEnergyBridgeOutputAccessProvider energyBridge) {
        this.energyBridge = energyBridge;
    }
    
    public boolean canConnect(@Nonnull final IMjConnector other) {
        return true;
    }
}
