// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.plant;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.ITooltipCallback;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import jeresources.util.TranslationHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import jeresources.reference.Resources;
import jeresources.jei.JEIConfig;
import jeresources.jei.BlankJEIRecipeCategory;

public class PlantCategory extends BlankJEIRecipeCategory<PlantWrapper>
{
    private static final int GRASS_X = 79;
    private static final int GRASS_Y = 10;
    private static final int OUTPUT_X = 6;
    private static final int OUTPUT_SCALE = 20;
    private static final int OUTPUT_Y = 60;
    
    public PlantCategory() {
        super((IDrawable)JEIConfig.getJeiHelpers().getGuiHelper().createDrawable(Resources.Gui.Jei.TABS, 0, 16, 16, 16));
    }
    
    @Nonnull
    public String getUid() {
        return "jeresources.plant";
    }
    
    @Nonnull
    public String getTitle() {
        return TranslationHelper.translateToLocal("jer.plant.title");
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)Resources.Gui.Jei.PLANT;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final PlantWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 79, 10);
        int xOffset = 0;
        int yOffset = 0;
        for (int i = 0; i < ingredients.getOutputs(VanillaTypes.ITEM).size(); ++i) {
            recipeLayout.getItemStacks().init(i + 1, false, 6 + xOffset, 60 + yOffset);
            xOffset += 20;
            if (xOffset > 147) {
                xOffset = 0;
                yOffset += 20;
            }
        }
        recipeLayout.getItemStacks().set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
        recipeLayout.getItemStacks().addTooltipCallback((ITooltipCallback)recipeWrapper);
        for (int i = 0; i < ingredients.getOutputs(VanillaTypes.ITEM).size(); ++i) {
            recipeLayout.getItemStacks().set(i + 1, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(i));
        }
    }
}
