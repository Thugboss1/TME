// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.potions.IPotionEffect;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IPotionEffectEvent")
@ZenRegister
public interface IPotionEffectEvent
{
    @ZenGetter("potionEffect")
    IPotionEffect getPotionEffect();
}
