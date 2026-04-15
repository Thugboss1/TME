// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import net.minecraft.item.ItemStack;

public interface IStorageComponent
{
    int getBytes(final ItemStack p0);
    
    boolean isStorageComponent(final ItemStack p0);
}
