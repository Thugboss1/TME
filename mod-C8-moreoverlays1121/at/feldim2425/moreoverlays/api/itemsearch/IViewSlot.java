// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.api.itemsearch;

import net.minecraft.inventory.Slot;

public interface IViewSlot
{
    Slot getSlot();
    
    int getRenderPosX(final int p0, final int p1);
    
    int getRenderPosY(final int p0, final int p1);
    
    boolean canSearch();
}
