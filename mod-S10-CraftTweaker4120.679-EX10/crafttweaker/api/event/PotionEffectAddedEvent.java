// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.potions.IPotionEffect;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PotionEffectAddedEvent")
@ZenRegister
public interface PotionEffectAddedEvent extends IPotionEffectEvent, ILivingEvent
{
    @ZenGetter("oldEffect")
    IPotionEffect getOldEffect();
    
    @ZenGetter("newEffect")
    default IPotionEffect getNewEffect() {
        return this.getPotionEffect();
    }
}
