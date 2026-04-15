// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import java.util.Iterator;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.inventory.ShapelessHunterWeaponRecipe;
import mezz.jei.api.recipe.IRecipeHandler;

public class ShapelessHunterWeaponRecipeHandler implements IRecipeHandler<ShapelessHunterWeaponRecipe>
{
    @Nonnull
    public String getRecipeCategoryUid(@Nonnull final ShapelessHunterWeaponRecipe recipe) {
        return "vampirism.hunter_weapon";
    }
    
    @Nonnull
    public Class<ShapelessHunterWeaponRecipe> getRecipeClass() {
        return ShapelessHunterWeaponRecipe.class;
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final ShapelessHunterWeaponRecipe recipe) {
        return (IRecipeWrapper)new ShapelessHunterWeaponRecipeWrapper(recipe);
    }
    
    public boolean isRecipeValid(@Nonnull final ShapelessHunterWeaponRecipe recipe) {
        int inputCount = 0;
        for (final Object input : recipe.recipeItems) {
            if (!(input instanceof ItemStack) || ((ItemStack)input).func_190926_b()) {
                VampirismMod.log.w("JeiCompat", "Recipe has an input that is not an ItemStack. {Output:%s,Inputs:%s}", recipe.getRecipeOutput(), recipe.recipeItems);
                return false;
            }
            ++inputCount;
        }
        if (inputCount > 16) {
            VampirismMod.log.w("JeiCompat", "Recipe has too many inputs. {Output:%s,Inputs:%s}", recipe.getRecipeOutput(), recipe.recipeItems);
            return false;
        }
        return inputCount > 0;
    }
}
