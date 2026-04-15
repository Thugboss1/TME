// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.recipes;

import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.IFurnaceRecipe")
@ZenRegister
public interface IFurnaceRecipe
{
    @ZenMethod
    @ZenGetter("commandString")
    String toCommandString();
    
    @ZenGetter("input")
    IItemStack getInput();
    
    @ZenGetter("output")
    IItemStack getOutput();
    
    @ZenGetter("xp")
    float getXp();
}
