// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.squeezer;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.recipes.ISqueezerRecipe;

public class SqueezerRecipeWrapper extends AbstractSqueezerRecipeWrapper<ISqueezerRecipe>
{
    public SqueezerRecipeWrapper(final ISqueezerRecipe recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final NonNullList<ItemStack> resources = this.getRecipe().getResources();
        ingredients.setInputs(VanillaTypes.ITEM, (List)resources);
        final ItemStack remnants = this.getRecipe().getRemnants();
        if (!remnants.func_190926_b()) {
            ingredients.setOutput(VanillaTypes.ITEM, (Object)remnants);
        }
        ingredients.setOutput(VanillaTypes.FLUID, (Object)this.getRecipe().getFluidOutput());
    }
    
    @Override
    public float getRemnantsChance() {
        return this.getRecipe().getRemnantsChance();
    }
}
