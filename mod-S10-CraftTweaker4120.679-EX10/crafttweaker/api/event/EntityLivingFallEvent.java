// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityLivingFallEvent")
@ZenRegister
public interface EntityLivingFallEvent extends ILivingEvent, IEventCancelable
{
    @ZenGetter("distance")
    float getDistance();
    
    @ZenSetter("distance")
    void setDistance(final float p0);
    
    @ZenGetter("damageMultiplier")
    float getDamageMultiplier();
    
    @ZenSetter("damageMultiplier")
    void setDamageMultiplier(final float p0);
}
