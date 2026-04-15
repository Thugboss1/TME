// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntityFishHook;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.ItemFishedEvent")
@ZenRegister
public interface ItemFishedEvent extends IPlayerEvent, IEventCancelable
{
    @ZenGetter("damage")
    int getRodDamage();
    
    @ZenSetter("additionalDamage")
    void additionalDamage(final int p0);
    
    @ZenGetter("drops")
    IItemStack[] getDrops();
    
    @ZenGetter("fishHook")
    default IEntityFishHook getFishHook() {
        return null;
    }
}
