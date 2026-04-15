// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import noppes.npcs.api.item.IItemStack;

public interface IContainer
{
    int getSize();
    
    IItemStack getSlot(final int p0);
    
    void setSlot(final int p0, final IItemStack p1);
    
    IInventory getMCInventory();
    
    Container getMCContainer();
    
    int count(final IItemStack p0, final boolean p1, final boolean p2);
    
    IItemStack[] getItems();
}
