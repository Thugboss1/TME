// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fermenter;

import forestry.core.render.ForestryResource;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.util.ResourceLocation;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class FermenterRecipeCategory extends ForestryRecipeCategory<FermenterRecipeWrapper>
{
    private static final int resourceSlot = 0;
    private static final int fuelSlot = 1;
    private static final int inputTank = 0;
    private static final int outputTank = 1;
    private static final ResourceLocation guiTexture;
    private final IDrawableAnimated progressBar0;
    private final IDrawableAnimated progressBar1;
    private final IDrawable tankOverlay;
    
    public FermenterRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(FermenterRecipeCategory.guiTexture, 34, 18, 108, 60), "tile.for.fermenter.name");
        final IDrawableStatic progressBarDrawable0 = guiHelper.createDrawable(FermenterRecipeCategory.guiTexture, 176, 60, 4, 18);
        this.progressBar0 = guiHelper.createAnimatedDrawable(progressBarDrawable0, 40, IDrawableAnimated.StartDirection.BOTTOM, false);
        final IDrawableStatic progressBarDrawable2 = guiHelper.createDrawable(FermenterRecipeCategory.guiTexture, 176, 78, 4, 18);
        this.progressBar1 = guiHelper.createAnimatedDrawable(progressBarDrawable2, 80, IDrawableAnimated.StartDirection.BOTTOM, false);
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(FermenterRecipeCategory.guiTexture, 192, 0, 16, 58);
    }
    
    public String getUid() {
        return "forestry.fermenter";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.progressBar0.draw(minecraft, 40, 14);
        this.progressBar1.draw(minecraft, 64, 28);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FermenterRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 50, 4);
        guiItemStacks.init(1, true, 40, 38);
        guiFluidStacks.init(0, true, 1, 1, 16, 58, 3000, false, this.tankOverlay);
        guiFluidStacks.init(1, false, 91, 1, 16, 58, 3000, false, this.tankOverlay);
        guiItemStacks.set(ingredients);
        guiFluidStacks.set(ingredients);
    }
    
    static {
        guiTexture = new ForestryResource("textures/gui/fermenter.png");
    }
}
