// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page.reciperenderer;

import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public class ShapelessOreRecipeRenderer extends ShapelessRecipesRenderer
{
    public ShapelessOreRecipeRenderer(final ShapelessOreRecipe recipe) {
        super(new ShapelessRecipes(recipe.func_193358_e(), recipe.func_77571_b(), recipe.func_192400_c()));
    }
}
