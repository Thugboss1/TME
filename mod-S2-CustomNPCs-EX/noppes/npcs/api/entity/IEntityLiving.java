// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.api.IPos;
import net.minecraft.entity.EntityLiving;

public interface IEntityLiving<T extends EntityLiving> extends IEntityLivingBase<T>
{
    boolean isNavigating();
    
    void clearNavigation();
    
    void navigateTo(final double p0, final double p1, final double p2, final double p3);
    
    void jump();
    
    T getMCEntity();
    
    IPos getNavigationPath();
}
