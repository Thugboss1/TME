// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.database;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawable;
import binnie.genetics.Genetics;
import mezz.jei.api.recipe.IRecipeCategory;

public class DatabaseRecipeCategory implements IRecipeCategory<DatabaseRecipeWrapper>
{
    public String getUid() {
        return "binnie.genetics.database";
    }
    
    public String getTitle() {
        return "Genetic Database";
    }
    
    public String getModName() {
        return Genetics.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)GeneticsJeiPlugin.guiHelper.createBlankDrawable(140, 75);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final DatabaseRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 30, 0);
        itemStacks.init(1, true, 58, 18);
        itemStacks.init(2, false, 85, 0);
        itemStacks.set(ingredients);
        final IDrawable slot = (IDrawable)GeneticsJeiPlugin.guiHelper.getSlotDrawable();
        itemStacks.setBackground(0, slot);
        itemStacks.setBackground(2, slot);
    }
}
