// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class ClimateCapabilities
{
    @CapabilityInject(IClimateListener.class)
    public static Capability<IClimateListener> CLIMATE_LISTENER;
    @CapabilityInject(IClimateListener.class)
    public static Capability<IClimateTransformer> CLIMATE_TRANSFORMER;
}
