// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.villager;

import mezz.jei.api.recipe.IRecipeWrapper;
import jeresources.collection.TradeList;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IFocus;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import jeresources.util.TranslationHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import jeresources.reference.Resources;
import jeresources.jei.JEIConfig;
import jeresources.jei.BlankJEIRecipeCategory;

public class VillagerCategory extends BlankJEIRecipeCategory<VillagerWrapper>
{
    protected static final int X_FIRST_ITEM = 95;
    protected static final int X_ITEM_DISTANCE = 18;
    protected static final int X_ITEM_RESULT = 150;
    protected static final int Y_ITEM_DISTANCE = 22;
    
    public VillagerCategory() {
        super((IDrawable)JEIConfig.getJeiHelpers().getGuiHelper().createDrawable(Resources.Gui.Jei.TABS, 0, 0, 16, 16));
    }
    
    @Nonnull
    public String getUid() {
        return "jeresources.villager";
    }
    
    @Nonnull
    public String getTitle() {
        return TranslationHelper.translateToLocal("jer.villager.title");
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)Resources.Gui.Jei.VILLAGER;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final VillagerWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final IFocus<ItemStack> focus = (IFocus<ItemStack>)recipeLayout.getFocus();
        recipeWrapper.setFocus(focus);
        final int y = 22 * (6 - recipeWrapper.getPossibleLevels(focus).size()) / 2;
        for (int i = 0; i < recipeWrapper.getPossibleLevels(focus).size(); ++i) {
            recipeLayout.getItemStacks().init(3 * i, true, 95, y + i * 22);
            recipeLayout.getItemStacks().init(3 * i + 1, true, 113, y + i * 22);
            recipeLayout.getItemStacks().init(3 * i + 2, false, 150, y + i * 22);
        }
        int i = 0;
        for (final int level : recipeWrapper.getPossibleLevels(focus)) {
            final TradeList tradeList = recipeWrapper.getTrades(level).getFocusedList(focus);
            recipeLayout.getItemStacks().set(3 * i, (List)tradeList.getFirstBuyStacks());
            recipeLayout.getItemStacks().set(3 * i + 1, (List)tradeList.getSecondBuyStacks());
            recipeLayout.getItemStacks().set(3 * i + 2, (List)tradeList.getSellStacks());
            ++i;
        }
    }
}
