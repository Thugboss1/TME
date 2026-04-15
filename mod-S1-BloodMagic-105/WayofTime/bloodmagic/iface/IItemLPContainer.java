// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import net.minecraft.item.ItemStack;

public interface IItemLPContainer
{
    int getCapacity();
    
    void setStoredLP(final ItemStack p0, final int p1);
    
    int getStoredLP(final ItemStack p0);
}
