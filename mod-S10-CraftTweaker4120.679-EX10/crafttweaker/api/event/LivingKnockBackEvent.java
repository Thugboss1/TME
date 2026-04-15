// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.entity.IEntity;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.LivingKnockBackEvent")
@ZenRegister
public interface LivingKnockBackEvent extends ILivingEvent, IEventCancelable
{
    @ZenGetter("attacker")
    IEntity getAttacker();
    
    @ZenSetter("attacker")
    void setAttacker(final IEntity p0);
    
    @ZenGetter("strength")
    float getStrength();
    
    @ZenSetter("strength")
    void setStrength(final float p0);
    
    @ZenGetter("ratioX")
    double getRatioX();
    
    @ZenSetter("ratioX")
    void setRatioX(final double p0);
    
    @ZenGetter("ratioZ")
    double getRatioZ();
    
    @ZenSetter("ratioZ")
    void setRatioZ(final double p0);
    
    @ZenGetter("originalAttacker")
    IEntity getOriginalAttacker();
    
    @ZenGetter("originalStrength")
    float getOriginalStrength();
    
    @ZenGetter("originalRatioX")
    double getOriginalRatioX();
    
    @ZenGetter("originalRatioZ")
    double getOriginalRatioZ();
}
