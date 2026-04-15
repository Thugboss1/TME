// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.item.IIngredient")
@ZenRegister
public class IngredientCondition
{
    @ZenMethod
    public static IIngredient onlyDamaged(final IIngredient ingredient) {
        return ingredient.only(stack -> stack.getDamage() > 0);
    }
    
    @ZenMethod
    public static IIngredient onlyDamageAtLeast(final IIngredient ingredient, final int minDamage) {
        return ingredient.only(stack -> stack.getDamage() >= minDamage);
    }
    
    @ZenMethod
    public static IIngredient onlyDamageAtMost(final IIngredient ingredient, final int maxDamage) {
        return ingredient.only(stack -> stack.getDamage() <= maxDamage);
    }
    
    @ZenMethod
    public static IIngredient onlyDamageBetween(final IIngredient ingredient, final int minDamage, final int maxDamage) {
        return ingredient.only(stack -> stack.getDamage() >= minDamage && stack.getDamage() <= maxDamage);
    }
    
    @ZenMethod
    public static IIngredient onlyWithTag(final IIngredient ingredient, final IData data) {
        return ingredient.only(stack -> stack.getTag() != null && stack.getTag().contains(data));
    }
    
    @ZenMethod
    public static IIngredient onlyStack(final IIngredient ingredient, final int amount) {
        return ingredient.only(stack -> stack.getAmount() >= amount);
    }
}
