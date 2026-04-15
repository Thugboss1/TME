// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityAugment
{
    @CapabilityInject(IAugment.class)
    public static final Capability<IAugment> AUGMENT;
    
    private CapabilityAugment() {
    }
    
    static {
        AUGMENT = null;
    }
}
