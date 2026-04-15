// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.mob;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.gui.ITooltipCallback;
import jeresources.config.Settings;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import jeresources.util.TranslationHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import jeresources.reference.Resources;
import jeresources.jei.JEIConfig;
import jeresources.jei.BlankJEIRecipeCategory;

public class MobCategory extends BlankJEIRecipeCategory<MobWrapper>
{
    protected static final int X_FIRST_ITEM = 97;
    protected static final int Y_FIRST_ITEM = 43;
    
    public MobCategory() {
        super((IDrawable)JEIConfig.getJeiHelpers().getGuiHelper().createDrawable(Resources.Gui.Jei.TABS, 16, 16, 16, 16));
    }
    
    @Nonnull
    public String getUid() {
        return "jeresources.mob";
    }
    
    @Nonnull
    public String getTitle() {
        return TranslationHelper.translateToLocal("jer.mob.title");
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)Resources.Gui.Jei.MOB;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final MobWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        int xOffset = 0;
        int slot = 0;
        for (int i = 0; i < Settings.ITEMS_PER_ROW; ++i) {
            int yOffset = 0;
            for (int ii = 0; ii < Settings.ITEMS_PER_COLUMN; ++ii) {
                recipeLayout.getItemStacks().init(slot++, false, 97 + xOffset, 43 + yOffset);
                yOffset += 80 / Settings.ITEMS_PER_COLUMN;
            }
            xOffset += 72 / Settings.ITEMS_PER_ROW;
        }
        recipeLayout.getItemStacks().addTooltipCallback((ITooltipCallback)recipeWrapper);
        for (int i = 0; i < Math.min(recipeWrapper.getDrops().length, Settings.ITEMS_PER_ROW * Settings.ITEMS_PER_COLUMN); ++i) {
            recipeLayout.getItemStacks().set(i, (List)recipeWrapper.getDrops()[i].getDrops());
        }
    }
}
