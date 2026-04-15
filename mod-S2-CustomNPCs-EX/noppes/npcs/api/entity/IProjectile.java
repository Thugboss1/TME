// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity;

import noppes.npcs.api.item.IItemStack;
import net.minecraft.entity.projectile.EntityThrowable;

public interface IProjectile<T extends EntityThrowable> extends IThrowable<T>
{
    IItemStack getItem();
    
    void setItem(final IItemStack p0);
    
    boolean getHasGravity();
    
    void setHasGravity(final boolean p0);
    
    int getAccuracy();
    
    void setAccuracy(final int p0);
    
    void setHeading(final IEntity p0);
    
    void setHeading(final double p0, final double p1, final double p2);
    
    void setHeading(final float p0, final float p1);
    
    void enableEvents();
}
