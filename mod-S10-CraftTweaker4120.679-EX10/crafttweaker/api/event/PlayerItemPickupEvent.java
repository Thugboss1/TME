// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntityItem;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerItemPickupEvent")
@ZenRegister
public interface PlayerItemPickupEvent extends IPlayerEvent
{
    @ZenGetter("stackCopy")
    IItemStack getStackCopy();
    
    @ZenGetter("originalEntity")
    IEntityItem getOriginalEntity();
}
