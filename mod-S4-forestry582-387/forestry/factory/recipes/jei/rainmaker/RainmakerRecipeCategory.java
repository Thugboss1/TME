// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.rainmaker;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class RainmakerRecipeCategory extends ForestryRecipeCategory<RainmakerRecipeWrapper>
{
    private static final int SLOT_INPUT_INDEX = 0;
    private final IDrawable slot;
    
    public RainmakerRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createBlankDrawable(150, 30), "tile.for.rainmaker.name");
        this.slot = (IDrawable)guiHelper.getSlotDrawable();
    }
    
    public String getUid() {
        return "forestry.rainmaker";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        super.drawExtras(minecraft);
        this.slot.draw(minecraft);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final RainmakerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 0);
        guiItemStacks.set(ingredients);
    }
}
