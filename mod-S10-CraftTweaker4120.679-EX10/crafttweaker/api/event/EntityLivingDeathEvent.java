// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityLivingDeathEvent")
@ZenRegister
public interface EntityLivingDeathEvent extends ILivingEvent, IEventCancelable
{
    @ZenGetter("damageSource")
    IDamageSource getDamageSource();
}
