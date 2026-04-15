// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world.capability;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityFractureLocations
{
    @CapabilityInject(IFractureLocations.class)
    public static final Capability<IFractureLocations> FRACTURE_LOCATIONS;
    
    private CapabilityFractureLocations() {
    }
    
    static {
        FRACTURE_LOCATIONS = null;
    }
}
