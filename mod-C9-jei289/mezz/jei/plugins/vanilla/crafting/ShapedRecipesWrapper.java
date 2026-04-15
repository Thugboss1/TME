// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import net.minecraft.item.crafting.IRecipe;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import net.minecraft.item.crafting.ShapedRecipes;

public class ShapedRecipesWrapper extends ShapelessRecipeWrapper<ShapedRecipes> implements IShapedCraftingRecipeWrapper
{
    public ShapedRecipesWrapper(final IJeiHelpers jeiHelpers, final ShapedRecipes recipe) {
        super(jeiHelpers, (IRecipe)recipe);
    }
    
    @Override
    public int getWidth() {
        return ((ShapedRecipes)this.recipe).field_77576_b;
    }
    
    @Override
    public int getHeight() {
        return ((ShapedRecipes)this.recipe).field_77577_c;
    }
}
