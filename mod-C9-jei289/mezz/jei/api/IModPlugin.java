// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IModIngredientRegistration;

public interface IModPlugin
{
    default void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
    }
    
    default void registerIngredients(final IModIngredientRegistration registry) {
    }
    
    default void registerCategories(final IRecipeCategoryRegistration registry) {
    }
    
    default void register(final IModRegistry registry) {
    }
    
    default void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
    }
}
