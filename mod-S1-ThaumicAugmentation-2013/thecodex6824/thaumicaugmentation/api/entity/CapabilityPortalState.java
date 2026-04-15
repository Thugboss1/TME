// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityPortalState
{
    @CapabilityInject(IPortalState.class)
    public static Capability<IPortalState> PORTAL_STATE;
    
    private CapabilityPortalState() {
    }
    
    static {
        CapabilityPortalState.PORTAL_STATE = null;
    }
}
