// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity;

import noppes.npcs.api.item.IItemStack;
import net.minecraft.entity.item.EntityItem;

public interface IEntityItem<T extends EntityItem> extends IEntity<T>
{
    String getOwner();
    
    void setOwner(final String p0);
    
    int getPickupDelay();
    
    void setPickupDelay(final int p0);
    
    long getAge();
    
    void setAge(final long p0);
    
    int getLifeSpawn();
    
    void setLifeSpawn(final int p0);
    
    IItemStack getItem();
    
    void setItem(final IItemStack p0);
}
