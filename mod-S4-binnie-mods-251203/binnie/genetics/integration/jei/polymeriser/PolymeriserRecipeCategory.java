// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.polymeriser;

import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.client.Minecraft;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawable;
import binnie.genetics.Genetics;
import mezz.jei.api.recipe.IRecipeCategory;

public class PolymeriserRecipeCategory implements IRecipeCategory<PolymeriserRecipeWrapper>
{
    public String getUid() {
        return "binnie.genetics.polymeriser";
    }
    
    public String getTitle() {
        return "Polymerisation";
    }
    
    public String getModName() {
        return Genetics.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)GeneticsJeiPlugin.guiHelper.createBlankDrawable(130, 60);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        final IDrawable arrow = GeneticsJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 69, 25);
        final IDrawableAnimated arrowAnimated = GeneticsJeiPlugin.drawables.getArrowAnimated();
        arrowAnimated.draw(minecraft, 69, 25);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PolymeriserRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 42, 21);
        itemStacks.init(1, true, 42, 42);
        itemStacks.init(2, false, 92, 21);
        itemStacks.set(ingredients);
        final IDrawable slot = (IDrawable)GeneticsJeiPlugin.guiHelper.getSlotDrawable();
        for (int i = 0; i <= 2; ++i) {
            itemStacks.setBackground(i, slot);
        }
        itemStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
            if (slotIndex == 1) {
                tooltip.add("5x Processing Speed");
            }
        });
        final IDrawable tank = GeneticsJeiPlugin.drawables.getTank();
        final IDrawable tankOverlay = GeneticsJeiPlugin.drawables.getTankOverlay();
        final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
        fluidStacks.init(0, true, 1, 1, 16, 58, 10000, false, tankOverlay);
        fluidStacks.setBackground(0, tank);
        fluidStacks.init(1, true, 21, 1, 16, 58, 10000, false, tankOverlay);
        fluidStacks.setBackground(1, tank);
        fluidStacks.set(ingredients);
    }
}
