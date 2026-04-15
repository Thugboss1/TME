// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.inventory.ShapelessHunterWeaponRecipe;

public class ShapelessHunterWeaponRecipeWrapper extends HunterWeaponRecipeWrapper
{
    @Nonnull
    private final ShapelessHunterWeaponRecipe recipe;
    
    protected ShapelessHunterWeaponRecipeWrapper(@Nonnull final ShapelessHunterWeaponRecipe recipe) {
        super(recipe);
        this.recipe = recipe;
        for (final Object input : this.recipe.recipeItems) {
            if (input instanceof ItemStack) {
                final ItemStack itemStack = (ItemStack)input;
                if (itemStack.func_190916_E() == 1) {
                    continue;
                }
                itemStack.func_190920_e(1);
            }
        }
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        super.getIngredients(ingredients);
        ingredients.setInputs((Class)ItemStack.class, (List)this.recipe.recipeItems);
        final ItemStack recipeOutput = this.recipe.getRecipeOutput();
        if (!recipeOutput.func_190926_b()) {
            ingredients.setOutput((Class)ItemStack.class, (Object)recipeOutput);
        }
    }
}
