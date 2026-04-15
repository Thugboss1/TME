// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.damage.IDamageSource;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.LootingLevelEvent")
@ZenRegister
public interface LootingLevelEvent extends ILivingEvent
{
    @ZenGetter("lootingLevel")
    int getLootingLevel();
    
    @ZenSetter("lootingLevel")
    void setLootingLevel(final int p0);
    
    @ZenGetter("damageSource")
    IDamageSource getDamageSource();
}
