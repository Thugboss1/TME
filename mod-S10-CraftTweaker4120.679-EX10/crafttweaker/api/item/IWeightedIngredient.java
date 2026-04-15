// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IWeightedIngredient")
@ZenRegister
public interface IWeightedIngredient
{
    @ZenGetter("ingredient")
    IIngredient getIngredient();
    
    @ZenGetter("chance")
    float getChance();
    
    @ZenGetter("percent")
    float getPercent();
}
