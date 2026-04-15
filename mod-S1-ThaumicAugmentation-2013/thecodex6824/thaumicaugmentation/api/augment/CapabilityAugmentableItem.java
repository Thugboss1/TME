// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityAugmentableItem
{
    @CapabilityInject(IAugmentableItem.class)
    public static final Capability<IAugmentableItem> AUGMENTABLE_ITEM;
    
    private CapabilityAugmentableItem() {
    }
    
    static {
        AUGMENTABLE_ITEM = null;
    }
}
