// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityWardAuthenticator
{
    @CapabilityInject(IWardAuthenticator.class)
    public static final Capability<IWardAuthenticator> WARD_AUTHENTICATOR;
    
    private CapabilityWardAuthenticator() {
    }
    
    static {
        WARD_AUTHENTICATOR = null;
    }
}
