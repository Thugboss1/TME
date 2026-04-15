// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityBiomeSelector
{
    @CapabilityInject(IBiomeSelector.class)
    public static final Capability<IBiomeSelector> BIOME_SELECTOR;
    
    private CapabilityBiomeSelector() {
    }
    
    static {
        BIOME_SELECTOR = null;
    }
}
