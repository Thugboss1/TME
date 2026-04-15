// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.entity;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilityWardOwnerProvider
{
    @CapabilityInject(IWardOwnerProvider.class)
    public static final Capability<IWardOwnerProvider> WARD_OWNER;
    
    private CapabilityWardOwnerProvider() {
    }
    
    static {
        WARD_OWNER = null;
    }
}
