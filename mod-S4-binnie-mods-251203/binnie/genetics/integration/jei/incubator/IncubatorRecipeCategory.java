// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.incubator;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import binnie.genetics.Genetics;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.IRecipeCategory;

public class IncubatorRecipeCategory implements IRecipeCategory<IncubatorRecipeWrapper>
{
    private final IDrawableAnimated arrowAnimated;
    
    public IncubatorRecipeCategory() {
        this.arrowAnimated = GeneticsJeiPlugin.drawables.createArrowAnimated(56);
    }
    
    public String getUid() {
        return "binnie.genetics.incubator";
    }
    
    public String getTitle() {
        return "Incubation";
    }
    
    public String getModName() {
        return Genetics.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)GeneticsJeiPlugin.guiHelper.createBlankDrawable(112, 60);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        final IDrawable arrow = GeneticsJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 49, 26);
        this.arrowAnimated.draw(minecraft, 49, 26);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IncubatorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IDrawable tank = GeneticsJeiPlugin.drawables.getTank();
        final IDrawable tankOverlay = GeneticsJeiPlugin.drawables.getTankOverlay();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 1, 1, 16, 58, 50, false, tankOverlay);
        fluidStacks.setBackground(0, tank);
        fluidStacks.init(1, false, 95, 1, 16, 58, 50, false, tankOverlay);
        fluidStacks.setBackground(1, tank);
        fluidStacks.set(ingredients);
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 22, 22);
        itemStacks.init(1, false, 72, 22);
        itemStacks.set(ingredients);
        final IDrawable slot = (IDrawable)GeneticsJeiPlugin.guiHelper.getSlotDrawable();
        itemStacks.setBackground(0, slot);
        itemStacks.setBackground(1, slot);
    }
}
