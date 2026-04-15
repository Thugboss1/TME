// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerVisibilityEvent")
@ZenRegister
public interface PlayerVisibilityEvent extends IPlayerEvent
{
    @ZenMethod
    void modifyVisibility(final double p0);
    
    @ZenGetter("modifier")
    double getModifier();
}
