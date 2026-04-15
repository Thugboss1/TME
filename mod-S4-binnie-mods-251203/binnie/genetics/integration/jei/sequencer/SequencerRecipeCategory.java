// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.sequencer;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawable;
import binnie.genetics.Genetics;
import mezz.jei.api.recipe.IRecipeCategory;

public class SequencerRecipeCategory implements IRecipeCategory<SequencerRecipeWrapper>
{
    public String getUid() {
        return "binnie.genetics.sequencer";
    }
    
    public String getTitle() {
        return "Sequencing";
    }
    
    public String getModName() {
        return Genetics.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)GeneticsJeiPlugin.guiHelper.createBlankDrawable(72, 41);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final SequencerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 0, 0);
        itemStacks.init(1, true, 0, 21);
        itemStacks.init(2, true, 52, 0);
        itemStacks.init(3, false, 52, 21);
        itemStacks.set(ingredients);
        final IDrawable slot = (IDrawable)GeneticsJeiPlugin.guiHelper.getSlotDrawable();
        for (int i = 0; i <= 3; ++i) {
            itemStacks.setBackground(i, slot);
        }
    }
}
