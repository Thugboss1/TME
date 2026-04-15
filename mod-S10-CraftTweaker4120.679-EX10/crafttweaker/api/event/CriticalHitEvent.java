// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntity;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.CriticalHitEvent")
@ZenRegister
public interface CriticalHitEvent extends IPlayerEvent, IEventHasResult
{
    @ZenGetter("target")
    IEntity getTarget();
    
    @ZenGetter("damageModifier")
    float getDamageModifier();
    
    @ZenSetter("damageModifier")
    void setDamageModifier(final float p0);
    
    @ZenGetter("oldDamageModifier")
    float getOldDamageModifier();
    
    @ZenGetter("isVanillaCrit")
    boolean isVanillaCrit();
}
