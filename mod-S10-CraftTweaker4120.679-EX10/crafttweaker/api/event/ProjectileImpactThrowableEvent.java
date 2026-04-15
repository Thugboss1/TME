// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.entity.IEntity;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.entity.IEntityThrowable;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ProjectileImpactThrowableEvent")
@ZenRegister
public interface ProjectileImpactThrowableEvent extends IProjectileImpactEvent, IEventCancelable
{
    @ZenGetter("throwable")
    default IEntityThrowable getThrowableNew() {
        CraftTweakerAPI.logError("Class " + this.getClass() + " doesn't override ProjectileImpactThrowableEvent#getThrowableNew");
        return null;
    }
    
    @Deprecated
    IEntity getThrowable();
    
    @ZenGetter("thrower")
    IEntityLivingBase getThrower();
}
