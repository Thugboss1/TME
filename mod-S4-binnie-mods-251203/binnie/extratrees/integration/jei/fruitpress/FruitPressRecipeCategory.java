// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.fruitpress;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.integration.jei.ExtraTreesJeiPlugin;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.IRecipeCategory;

public class FruitPressRecipeCategory implements IRecipeCategory<FruitPressRecipeWrapper>
{
    private final IDrawableAnimated arrowAnimated;
    
    public FruitPressRecipeCategory() {
        this.arrowAnimated = ExtraTreesJeiPlugin.drawables.createArrowAnimated(56);
    }
    
    public String getUid() {
        return "binnie.extratrees.fruitpress";
    }
    
    public String getTitle() {
        return "Fruit Press";
    }
    
    public String getModName() {
        return ExtraTrees.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)ExtraTreesJeiPlugin.guiHelper.createBlankDrawable(74, 60);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        final IDrawable arrow = ExtraTreesJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 27, 26);
        this.arrowAnimated.draw(minecraft, 27, 26);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FruitPressRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IDrawable tankOverlay = ExtraTreesJeiPlugin.drawables.getTankOverlay();
        final IDrawable tank = ExtraTreesJeiPlugin.drawables.getTank();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, false, 55, 1, 16, 58, 1000, false, tankOverlay);
        fluidStacks.setBackground(0, tank);
        fluidStacks.set(ingredients);
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 0, 22);
        itemStacks.set(ingredients);
        final IDrawable slot = (IDrawable)ExtraTreesJeiPlugin.guiHelper.getSlotDrawable();
        itemStacks.setBackground(0, slot);
    }
}
