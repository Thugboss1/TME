// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.item.IIngredient")
@ZenRegister
public class IngredientTransform
{
    @ZenMethod
    public static IIngredient transformDamage(final IIngredient ingredient) {
        return transformDamage(ingredient, 1);
    }
    
    @ZenMethod
    public static IIngredient transformDamage(final IIngredient ingredient, final int damage) {
        return ingredient.transformNew(item -> (item.getDamage() + damage > item.getMaxDamage()) ? null : item.withDamage(item.getDamage() + damage));
    }
    
    @ZenMethod
    public static IIngredient transformReplace(final IIngredient ingredient, final IItemStack withItem) {
        return ingredient.transformNew(item -> withItem);
    }
    
    @ZenMethod
    public static IIngredient transformConsume(final IIngredient ingredient, final int amount) {
        return ingredient.transform((item, player) -> {
            final int newAmount = Math.max(item.getAmount() - amount, 0);
            return (newAmount == 0) ? null : item.withAmount(newAmount);
        });
    }
    
    @ZenMethod
    public static IIngredient noReturn(final IIngredient ingredient) {
        return ingredient.transformNew(item -> null);
    }
    
    @ZenMethod
    public static IIngredient giveBack(final IIngredient ingredient, @Optional final IItemStack givenItem) {
        return ingredient.transform((item, byPlayer) -> {
            byPlayer.give((givenItem == null) ? item : givenItem);
            return null;
        });
    }
    
    @ZenMethod
    public static IIngredient reuse(final IIngredient ingredient) {
        return ingredient.transformNew(item -> item.withAmount(1));
    }
}
