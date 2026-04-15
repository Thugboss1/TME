// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import java.util.Map;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.IRecipeFunction")
@ZenRegister
public interface IRecipeFunction
{
    IItemStack process(final IItemStack p0, final Map<String, IItemStack> p1, final ICraftingInfo p2);
}
