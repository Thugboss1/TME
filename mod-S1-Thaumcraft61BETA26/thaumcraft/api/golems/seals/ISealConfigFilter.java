// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.golems.seals;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface ISealConfigFilter
{
    NonNullList<ItemStack> getInv();
    
    NonNullList<Integer> getSizes();
    
    int getFilterSize();
    
    ItemStack getFilterSlot(final int p0);
    
    int getFilterSlotSize(final int p0);
    
    void setFilterSlot(final int p0, final ItemStack p1);
    
    void setFilterSlotSize(final int p0, final int p1);
    
    boolean isBlacklist();
    
    void setBlacklist(final boolean p0);
    
    boolean hasStacksizeLimiters();
}
