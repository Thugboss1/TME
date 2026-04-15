// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity;

import net.minecraft.entity.Entity;
import noppes.npcs.api.entity.data.IMark;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.entity.EntityLivingBase;

public interface IEntityLivingBase<T extends EntityLivingBase> extends IEntity<T>
{
    float getHealth();
    
    void setHealth(final float p0);
    
    float getMaxHealth();
    
    void setMaxHealth(final float p0);
    
    boolean isAttacking();
    
    void setAttackTarget(final IEntityLivingBase p0);
    
    IEntityLivingBase getAttackTarget();
    
    IEntityLivingBase getLastAttacked();
    
    int getLastAttackedTime();
    
    boolean canSeeEntity(final IEntity p0);
    
    void swingMainhand();
    
    void swingOffhand();
    
    IItemStack getMainhandItem();
    
    void setMainhandItem(final IItemStack p0);
    
    IItemStack getOffhandItem();
    
    void setOffhandItem(final IItemStack p0);
    
    IItemStack getArmor(final int p0);
    
    void setArmor(final int p0, final IItemStack p1);
    
    void addPotionEffect(final int p0, final int p1, final int p2, final boolean p3);
    
    void clearPotionEffects();
    
    int getPotionEffect(final int p0);
    
    IMark addMark(final int p0);
    
    void removeMark(final IMark p0);
    
    IMark[] getMarks();
    
    boolean isChild();
    
    T getMCEntity();
    
    float getMoveForward();
    
    void setMoveForward(final float p0);
    
    float getMoveStrafing();
    
    void setMoveStrafing(final float p0);
    
    float getMoveVertical();
    
    void setMoveVertical(final float p0);
}
