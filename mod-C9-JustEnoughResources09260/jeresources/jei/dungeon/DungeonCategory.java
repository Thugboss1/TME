// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.dungeon;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IFocus;
import java.util.List;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import jeresources.util.TranslationHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import jeresources.reference.Resources;
import jeresources.jei.JEIConfig;
import jeresources.config.Settings;
import jeresources.jei.BlankJEIRecipeCategory;

public class DungeonCategory extends BlankJEIRecipeCategory<DungeonWrapper>
{
    protected static final int Y_FIRST_ITEM = 44;
    protected static final int X_FIRST_ITEM = 6;
    protected static int SPACING_Y;
    protected static int SPACING_X;
    protected static int ITEMS_PER_PAGE;
    
    public static void reloadSettings() {
        DungeonCategory.ITEMS_PER_PAGE = Settings.ITEMS_PER_COLUMN * Settings.ITEMS_PER_ROW * 2;
        DungeonCategory.SPACING_X = 166 / (Settings.ITEMS_PER_ROW * 2);
        DungeonCategory.SPACING_Y = 80 / Settings.ITEMS_PER_COLUMN;
    }
    
    public DungeonCategory() {
        super((IDrawable)JEIConfig.getJeiHelpers().getGuiHelper().createDrawable(Resources.Gui.Jei.TABS, 16, 0, 16, 16));
    }
    
    @Nonnull
    public String getUid() {
        return "jeresources.dungeon";
    }
    
    @Nonnull
    public String getTitle() {
        return TranslationHelper.translateToLocal("jer.dungeon.title");
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)Resources.Gui.Jei.DUNGEON;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final DungeonWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        int x = 6;
        int y = 44;
        for (int i = 0; i < Math.min(DungeonCategory.ITEMS_PER_PAGE, ingredients.getOutputs(VanillaTypes.ITEM).size()); ++i) {
            recipeLayout.getItemStacks().init(i, false, x, y);
            x += DungeonCategory.SPACING_X;
            if (x >= 6 + DungeonCategory.SPACING_X * Settings.ITEMS_PER_ROW * 2) {
                x = 6;
                y += DungeonCategory.SPACING_Y;
            }
        }
        recipeLayout.getItemStacks().addTooltipCallback((ITooltipCallback)recipeWrapper);
        final IFocus<ItemStack> focus = (IFocus<ItemStack>)recipeLayout.getFocus();
        for (int slots = Math.min(recipeWrapper.amountOfItems(focus), DungeonCategory.ITEMS_PER_PAGE), j = 0; j < slots; ++j) {
            recipeLayout.getItemStacks().set(j, (List)recipeWrapper.getItems(focus, j, slots));
        }
        recipeWrapper.resetLid();
    }
}
