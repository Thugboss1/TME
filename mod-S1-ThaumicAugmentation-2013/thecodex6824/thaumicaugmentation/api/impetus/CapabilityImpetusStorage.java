// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityImpetusStorage
{
    @CapabilityInject(IImpetusStorage.class)
    public static final Capability<IImpetusStorage> IMPETUS_STORAGE;
    
    private CapabilityImpetusStorage() {
    }
    
    static {
        IMPETUS_STORAGE = null;
    }
}
