// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.event.EnderTeleportEvent")
public interface EnderTeleportEvent extends IEventCancelable, ILivingEvent
{
    @ZenGetter("targetX")
    double getTargetX();
    
    @ZenSetter("targetX")
    void setTargetX(final double p0);
    
    @ZenGetter("targetY")
    double getTargetY();
    
    @ZenSetter("targetY")
    void setTargetY(final double p0);
    
    @ZenGetter("targetZ")
    double getTargetZ();
    
    @ZenSetter("targetZ")
    void setTargetZ(final double p0);
    
    @ZenGetter("attackDamage")
    float getAttackDamage();
    
    @ZenSetter("attackDamage")
    void setAttackDamage(final float p0);
}
