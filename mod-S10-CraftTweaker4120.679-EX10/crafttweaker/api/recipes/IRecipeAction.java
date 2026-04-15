// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.IRecipeAction")
@ZenRegister
public interface IRecipeAction
{
    void process(final IItemStack p0, final ICraftingInfo p1, final IPlayer p2);
}
