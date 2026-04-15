// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.item.ItemStack;

public interface IAugmentItem
{
    AugmentType getAugmentType(final ItemStack p0);
    
    String getAugmentIdentifier(final ItemStack p0);
    
    public enum AugmentType
    {
        BASIC, 
        ADVANCED, 
        MODE, 
        ENDER, 
        CREATIVE;
    }
}
