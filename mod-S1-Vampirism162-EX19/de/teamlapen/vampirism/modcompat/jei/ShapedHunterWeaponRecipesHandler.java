// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.inventory.ShapedHunterWeaponRecipe;
import mezz.jei.api.recipe.IRecipeHandler;

public class ShapedHunterWeaponRecipesHandler implements IRecipeHandler<ShapedHunterWeaponRecipe>
{
    @Nonnull
    public String getRecipeCategoryUid(@Nonnull final ShapedHunterWeaponRecipe recipe) {
        return "vampirism.hunter_weapon";
    }
    
    @Nonnull
    public Class<ShapedHunterWeaponRecipe> getRecipeClass() {
        return ShapedHunterWeaponRecipe.class;
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final ShapedHunterWeaponRecipe recipe) {
        return (IRecipeWrapper)new ShapedHunterWeaponRecipesWrapper(recipe);
    }
    
    public boolean isRecipeValid(@Nonnull final ShapedHunterWeaponRecipe recipe) {
        if (recipe.getRecipeOutput() == null) {
            return false;
        }
        int inputCount = 0;
        for (final ItemStack input : recipe.recipeItems) {
            if (!input.func_190926_b()) {
                ++inputCount;
            }
        }
        return inputCount > 0 && inputCount <= 16;
    }
}
