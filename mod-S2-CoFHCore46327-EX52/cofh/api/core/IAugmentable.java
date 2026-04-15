// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.core;

import net.minecraft.item.ItemStack;

public interface IAugmentable
{
    boolean installAugment(final ItemStack p0);
    
    boolean isValidAugment(final ItemStack p0);
    
    ItemStack[] getAugmentSlots();
    
    void updateAugmentStatus();
}
