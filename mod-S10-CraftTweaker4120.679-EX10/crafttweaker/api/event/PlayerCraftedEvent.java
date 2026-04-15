// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.recipes.ICraftingInventory;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerCraftedEvent")
@ZenRegister
public interface PlayerCraftedEvent extends IPlayerEvent
{
    @ZenGetter("output")
    IItemStack getOutput();
    
    @ZenGetter("inventory")
    ICraftingInventory getInventory();
}
