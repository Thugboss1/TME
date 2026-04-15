// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import net.minecraft.item.ItemStack;

public interface IItemEnum
{
    boolean isActive();
    
    String getDisplayName(final ItemStack p0);
    
    int ordinal();
    
    ItemStack get(final int p0);
    
    String name();
}
