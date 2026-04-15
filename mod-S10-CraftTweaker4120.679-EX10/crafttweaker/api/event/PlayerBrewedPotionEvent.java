// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerBrewedPotionEvent")
@ZenRegister
public interface PlayerBrewedPotionEvent extends IPlayerEvent
{
    @ZenGetter("potion")
    IItemStack getPotion();
}
