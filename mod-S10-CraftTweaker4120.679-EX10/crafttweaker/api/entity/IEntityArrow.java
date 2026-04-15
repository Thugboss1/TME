// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityArrow")
@ZenRegister
public interface IEntityArrow extends IEntity, IProjectile
{
    @ZenMethod
    @ZenSetter("damage")
    void setDamage(final double p0);
    
    @ZenMethod
    @ZenGetter("damage")
    double getDamage();
    
    @ZenMethod
    @ZenSetter("isCritical")
    void setIsCritical(final boolean p0);
    
    @ZenMethod
    @ZenGetter("isCritical")
    boolean getIsCritical();
    
    @ZenMethod
    @ZenGetter("knockbackStrength")
    int getKnockbackStrength();
    
    @ZenMethod
    @ZenSetter("knockbackStrength")
    void setKnockbackStrength(final int p0);
    
    @ZenMethod
    @ZenGetter("shake")
    int arrowShake();
    
    @ZenMethod
    @ZenSetter("shooter")
    void setShooter(final IEntity p0);
    
    @ZenMethod
    @ZenGetter("shooter")
    IEntity getShooter();
    
    @ZenMethod
    @ZenGetter("pickupStatus")
    String getPickupStatus();
    
    @ZenMethod
    @ZenSetter("pickupStatus")
    void setPickupStatus(final String p0);
    
    @ZenMethod
    void setPickupDisallowed();
    
    @ZenMethod
    void setPickupAllowed();
    
    @ZenMethod
    void setPickupCreativeOnly();
    
    @ZenMethod
    void shoot(final IEntity p0, final float p1, final float p2, final float p3, final float p4, final float p5);
}
