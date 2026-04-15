// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityImpetusNode
{
    @CapabilityInject(IImpetusNode.class)
    public static final Capability<IImpetusNode> IMPETUS_NODE;
    
    private CapabilityImpetusNode() {
    }
    
    static {
        IMPETUS_NODE = null;
    }
}
