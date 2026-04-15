// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraft.item.ItemStack;

public interface IDyeableItem
{
    int getDyedColor(final ItemStack p0);
    
    void setDyedColor(final ItemStack p0, final int p1);
    
    int getDefaultDyedColorForMeta(final int p0);
}
