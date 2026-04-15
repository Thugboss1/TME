// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.storage;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityWardStorage
{
    @CapabilityInject(IWardStorage.class)
    public static final Capability<IWardStorage> WARD_STORAGE;
    
    private CapabilityWardStorage() {
    }
    
    static {
        WARD_STORAGE = null;
    }
}
