// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.entity.IEntity;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.entity.IEntityArrow;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ProjectileImpactArrowEvent")
@ZenRegister
public interface ProjectileImpactArrowEvent extends IProjectileImpactEvent, IEventCancelable
{
    @ZenGetter("arrow")
    default IEntityArrow getArrowNew() {
        CraftTweakerAPI.logError("Class " + this.getClass() + " doesn't override ProjectileImpactArrowEvent#getArrowNew");
        return null;
    }
    
    @Deprecated
    IEntity getArrow();
    
    @ZenGetter("shooter")
    IEntity getShooter();
    
    @ZenGetter("damage")
    double getDamage();
    
    @ZenSetter("damage")
    void setDamage(final double p0);
    
    @ZenSetter("knockbackStrength")
    void setKnockbackStrength(final int p0);
    
    @ZenGetter("isCritical")
    boolean getIsCritical();
    
    @ZenSetter("isCritical")
    void setIsCritical(final boolean p0);
    
    @ZenGetter("pickupStatus")
    String getPickupStatus();
    
    @ZenMethod
    void setPickupDisallowed();
    
    @ZenMethod
    void setPickupAllowed();
    
    @ZenMethod
    void setPickupCreativeOnly();
}
