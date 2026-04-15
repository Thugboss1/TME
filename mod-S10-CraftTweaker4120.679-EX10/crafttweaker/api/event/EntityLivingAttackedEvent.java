// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityLivingAttackedEvent")
@ZenRegister
public interface EntityLivingAttackedEvent extends ILivingEvent, IEventCancelable
{
    @ZenGetter("damageSource")
    IDamageSource getDamageSource();
    
    @ZenGetter("amount")
    float getAmount();
}
