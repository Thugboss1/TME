// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.brewery;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.integration.jei.ExtraTreesJeiPlugin;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.IRecipeCategory;

public class BreweryRecipeCategory implements IRecipeCategory<BreweryRecipeWrapper>
{
    private final IDrawableAnimated arrowAnimated;
    
    public BreweryRecipeCategory() {
        this.arrowAnimated = ExtraTreesJeiPlugin.drawables.createArrowAnimated(56);
    }
    
    public String getUid() {
        return "binnie.extratrees.brewing";
    }
    
    public String getTitle() {
        return "Brewing";
    }
    
    public String getModName() {
        return ExtraTrees.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)ExtraTreesJeiPlugin.guiHelper.createBlankDrawable(130, 60);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        final IDrawable arrow = ExtraTreesJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 90, 25);
        this.arrowAnimated.draw(minecraft, 90, 25);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final BreweryRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IDrawable tank = ExtraTreesJeiPlugin.drawables.getTank();
        final IDrawable tankOverlay = ExtraTreesJeiPlugin.drawables.getTankOverlay();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 1, 1, 16, 58, 1000, false, tankOverlay);
        fluidStacks.setBackground(0, tank);
        fluidStacks.init(1, false, 113, 1, 16, 58, 1000, false, tankOverlay);
        fluidStacks.setBackground(1, tank);
        fluidStacks.set(ingredients);
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 21, 42);
        itemStacks.init(1, true, 42, 0);
        itemStacks.init(2, true, 42, 21);
        itemStacks.init(3, true, 42, 42);
        itemStacks.init(4, true, 63, 42);
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        itemStacks.set(0, (List)inputs.get(0));
        itemStacks.set(1, (List)inputs.get(1));
        itemStacks.set(2, (List)inputs.get(1));
        itemStacks.set(3, (List)inputs.get(1));
        itemStacks.set(4, (List)inputs.get(2));
        final IDrawable slot = (IDrawable)ExtraTreesJeiPlugin.guiHelper.getSlotDrawable();
        for (int i = 0; i <= 4; ++i) {
            itemStacks.setBackground(i, slot);
        }
    }
}
