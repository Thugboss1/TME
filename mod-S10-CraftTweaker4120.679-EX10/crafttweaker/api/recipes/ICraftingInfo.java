// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.world.IWorld;
import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.ICraftingInfo")
@ZenRegister
public interface ICraftingInfo
{
    @ZenGetter("inventory")
    ICraftingInventory getInventory();
    
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("dimensionID")
    int getDimension();
    
    @ZenGetter("world")
    IWorld getWorld();
}
