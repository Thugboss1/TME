// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import java.util.List;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.inventory.ShapedHunterWeaponRecipe;

public class ShapedHunterWeaponRecipesWrapper extends HunterWeaponRecipeWrapper
{
    @Nonnull
    private final ShapedHunterWeaponRecipe recipe;
    
    public ShapedHunterWeaponRecipesWrapper(@Nonnull final ShapedHunterWeaponRecipe recipe) {
        super(recipe);
        this.recipe = recipe;
    }
    
    public int getHeight() {
        return this.recipe.recipeHeight;
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        super.getIngredients(ingredients);
        ingredients.setInputs((Class)ItemStack.class, (List)Arrays.asList(this.recipe.recipeItems));
        final ItemStack output = this.recipe.getRecipeOutput();
        if (!output.func_190926_b()) {
            ingredients.setOutput((Class)ItemStack.class, (Object)output);
        }
    }
    
    public int getWidth() {
        return this.recipe.recipeWidth;
    }
}
