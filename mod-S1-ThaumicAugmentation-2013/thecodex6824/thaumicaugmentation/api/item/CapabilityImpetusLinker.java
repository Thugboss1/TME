// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityImpetusLinker
{
    @CapabilityInject(IImpetusLinker.class)
    public static final Capability<IImpetusLinker> IMPETUS_LINKER;
    
    private CapabilityImpetusLinker() {
    }
    
    static {
        IMPETUS_LINKER = null;
    }
}
