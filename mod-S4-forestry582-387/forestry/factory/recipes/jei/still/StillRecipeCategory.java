// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.still;

import forestry.core.render.ForestryResource;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class StillRecipeCategory extends ForestryRecipeCategory
{
    private static final int inputTank = 0;
    private static final int outputTank = 1;
    private static final ResourceLocation guiTexture;
    private final IDrawable tankOverlay;
    private final IDrawableAnimated progressBar;
    
    public StillRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(StillRecipeCategory.guiTexture, 34, 14, 108, 60), "tile.for.still.name");
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(StillRecipeCategory.guiTexture, 176, 0, 16, 58);
        final IDrawableStatic progressBarDrawable0 = guiHelper.createDrawable(StillRecipeCategory.guiTexture, 176, 74, 4, 18);
        this.progressBar = guiHelper.createAnimatedDrawable(progressBarDrawable0, 20, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public String getUid() {
        return "forestry.still";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.progressBar.draw(minecraft, 50, 3);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiFluidStacks.init(0, true, 1, 1, 16, 58, 10000, false, this.tankOverlay);
        guiFluidStacks.init(1, false, 91, 1, 16, 58, 10000, false, this.tankOverlay);
        guiFluidStacks.set(ingredients);
    }
    
    static {
        guiTexture = new ForestryResource("textures/gui/still.png");
    }
}
