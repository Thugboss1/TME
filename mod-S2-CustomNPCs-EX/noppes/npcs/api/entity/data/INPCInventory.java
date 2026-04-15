// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

import noppes.npcs.api.item.IItemStack;

public interface INPCInventory
{
    IItemStack getRightHand();
    
    void setRightHand(final IItemStack p0);
    
    IItemStack getLeftHand();
    
    void setLeftHand(final IItemStack p0);
    
    IItemStack getProjectile();
    
    void setProjectile(final IItemStack p0);
    
    IItemStack getArmor(final int p0);
    
    void setArmor(final int p0, final IItemStack p1);
    
    void setDropItem(final int p0, final IItemStack p1, final int p2);
    
    IItemStack getDropItem(final int p0);
    
    int getExpMin();
    
    int getExpMax();
    
    int getExpRNG();
    
    void setExp(final int p0, final int p1);
    
    IItemStack[] getItemsRNG();
}
