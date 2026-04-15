// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page.reciperenderer;

import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ShapedOreRecipeRenderer extends ShapedRecipesRenderer
{
    public ShapedOreRecipeRenderer(final ShapedOreRecipe recipe) {
        super(new ShapedRecipes(recipe.func_193358_e(), recipe.getWidth(), recipe.getHeight(), recipe.func_192400_c(), recipe.func_77571_b()));
    }
}
