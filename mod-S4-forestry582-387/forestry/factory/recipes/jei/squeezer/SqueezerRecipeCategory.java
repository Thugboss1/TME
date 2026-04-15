// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.squeezer;

import forestry.core.render.ForestryResource;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.ITooltipCallback;
import forestry.core.recipes.jei.ForestryTooltipCallback;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.util.ResourceLocation;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class SqueezerRecipeCategory extends ForestryRecipeCategory<AbstractSqueezerRecipeWrapper>
{
    private static final int[][] INPUTS;
    private static final int craftOutputSlot = 0;
    private static final int craftInputSlot = 1;
    private static final int outputTank = 0;
    private static final ResourceLocation guiTexture;
    private final IDrawableAnimated arrow;
    private final IDrawable tankOverlay;
    
    public SqueezerRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createDrawable(SqueezerRecipeCategory.guiTexture, 9, 16, 158, 62), "tile.for.squeezer.name");
        final IDrawableStatic arrowDrawable = guiHelper.createDrawable(SqueezerRecipeCategory.guiTexture, 176, 60, 43, 18);
        this.arrow = guiHelper.createAnimatedDrawable(arrowDrawable, 200, IDrawableAnimated.StartDirection.LEFT, false);
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(SqueezerRecipeCategory.guiTexture, 176, 0, 16, 58);
    }
    
    public String getUid() {
        return "forestry.squeezer";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.arrow.draw(minecraft, 67, 25);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final AbstractSqueezerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        for (int i = 0; i < SqueezerRecipeCategory.INPUTS.length; ++i) {
            guiItemStacks.init(1 + i, true, 7 + SqueezerRecipeCategory.INPUTS[i][0] * 18, 4 + SqueezerRecipeCategory.INPUTS[i][1] * 18);
        }
        guiItemStacks.init(0, false, 87, 43);
        guiFluidStacks.init(0, false, 113, 2, 16, 58, 10000, false, this.tankOverlay);
        final ForestryTooltipCallback tooltip = new ForestryTooltipCallback();
        final float chance = recipeWrapper.getRemnantsChance();
        tooltip.addChanceTooltip(0, chance);
        guiItemStacks.addTooltipCallback((ITooltipCallback)tooltip);
        guiItemStacks.set(ingredients);
        guiFluidStacks.set(ingredients);
    }
    
    static {
        INPUTS = new int[][] { { 0, 0 }, { 1, 0 }, { 2, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 0, 2 }, { 1, 2 }, { 2, 2 } };
        guiTexture = new ForestryResource("textures/gui/squeezersocket.png");
    }
}
