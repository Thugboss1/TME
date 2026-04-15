// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.bottler;

import forestry.core.render.ForestryResource;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class BottlerRecipeCategory extends ForestryRecipeCategory<BottlerRecipeWrapper>
{
    private static final int inputFull = 0;
    private static final int outputEmpty = 1;
    private static final int inputEmpty = 2;
    private static final int outputFull = 3;
    private static final int tankIndex = 0;
    private static final ResourceLocation guiTexture;
    private final IDrawable slot;
    private final IDrawable tank;
    private final IDrawable arrowDown;
    private final IDrawable tankOverlay;
    
    public BottlerRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createBlankDrawable(62, 60), "tile.for.bottler.name");
        this.slot = (IDrawable)guiHelper.getSlotDrawable();
        this.tank = (IDrawable)guiHelper.createDrawable(BottlerRecipeCategory.guiTexture, 79, 13, 18, 60);
        this.arrowDown = (IDrawable)guiHelper.createDrawable(BottlerRecipeCategory.guiTexture, 20, 25, 12, 8);
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(BottlerRecipeCategory.guiTexture, 176, 0, 16, 58);
    }
    
    public String getUid() {
        return "forestry.bottler";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.slot.draw(minecraft, 0, 0);
        this.arrowDown.draw(minecraft, 3, 26);
        this.slot.draw(minecraft, 0, 42);
        this.tank.draw(minecraft, 22, 0);
        this.slot.draw(minecraft, 44, 0);
        this.arrowDown.draw(minecraft, 47, 26);
        this.slot.draw(minecraft, 44, 42);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final BottlerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final IGuiFluidStackGroup guiFluidStacks = recipeLayout.getFluidStacks();
        if (recipeWrapper.fillRecipe) {
            guiItemStacks.init(2, true, 44, 0);
            guiItemStacks.init(3, false, 44, 42);
            guiFluidStacks.init(0, true, 23, 1, 16, 58, 10000, false, this.tankOverlay);
        }
        else {
            guiItemStacks.init(0, true, 0, 0);
            guiItemStacks.init(1, false, 0, 42);
            guiFluidStacks.init(0, false, 23, 1, 16, 58, 10000, false, this.tankOverlay);
        }
        guiItemStacks.set(ingredients);
        guiFluidStacks.set(ingredients);
    }
    
    static {
        guiTexture = new ForestryResource("textures/gui/bottler.png");
    }
}
