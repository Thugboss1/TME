// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.moistener;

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

public class MoistenerRecipeCategory extends ForestryRecipeCategory<MoistenerRecipeWrapper>
{
    private static final int resourceSlot = 0;
    private static final int productSlot = 1;
    private static final int fuelItemSlot = 2;
    private static final int fuelProductSlot = 3;
    private static final int inputTank = 0;
    private static final ResourceLocation guiTexture;
    private final IDrawableAnimated arrow;
    private final IDrawableAnimated progressBar;
    private final IDrawable tankOverlay;
    
    public MoistenerRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(MoistenerRecipeCategory.guiTexture, 15, 15, 145, 60), "tile.for.moistener.name");
        final IDrawableStatic arrowDrawable = guiHelper.createDrawable(MoistenerRecipeCategory.guiTexture, 176, 91, 29, 55);
        this.arrow = guiHelper.createAnimatedDrawable(arrowDrawable, 80, IDrawableAnimated.StartDirection.BOTTOM, false);
        final IDrawableStatic progressBar = guiHelper.createDrawable(MoistenerRecipeCategory.guiTexture, 176, 74, 16, 15);
        this.progressBar = guiHelper.createAnimatedDrawable(progressBar, 160, IDrawableAnimated.StartDirection.LEFT, false);
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(MoistenerRecipeCategory.guiTexture, 176, 0, 16, 58);
    }
    
    public String getUid() {
        return "forestry.moistener";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.arrow.draw(minecraft, 78, 2);
        this.progressBar.draw(minecraft, 109, 22);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final MoistenerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        guiItemStacks.init(0, true, 127, 3);
        guiItemStacks.init(2, true, 23, 42);
        guiItemStacks.init(1, false, 127, 39);
        guiItemStacks.init(3, false, 89, 21);
        guiFluidStacks.init(0, true, 1, 1, 16, 58, 10000, false, this.tankOverlay);
        guiItemStacks.set(ingredients);
        guiFluidStacks.set(ingredients);
    }
    
    static {
        guiTexture = new ForestryResource("textures/gui/moistener.png");
    }
}
