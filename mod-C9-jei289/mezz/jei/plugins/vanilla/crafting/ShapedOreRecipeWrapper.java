// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import net.minecraft.item.crafting.IRecipe;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ShapedOreRecipeWrapper extends ShapelessRecipeWrapper<ShapedOreRecipe> implements IShapedCraftingRecipeWrapper
{
    public ShapedOreRecipeWrapper(final IJeiHelpers jeiHelpers, final ShapedOreRecipe recipe) {
        super(jeiHelpers, (IRecipe)recipe);
    }
    
    @Override
    public int getWidth() {
        return ((ShapedOreRecipe)this.recipe).getWidth();
    }
    
    @Override
    public int getHeight() {
        return ((ShapedOreRecipe)this.recipe).getHeight();
    }
}
