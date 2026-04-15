// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.enchantment;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import jeresources.util.TranslationHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import jeresources.reference.Resources;
import jeresources.jei.JEIConfig;
import jeresources.jei.BlankJEIRecipeCategory;

public class EnchantmentCategory extends BlankJEIRecipeCategory<EnchantmentWrapper>
{
    private static final int ITEM_X = 12;
    private static final int ITEM_Y = 11;
    
    public EnchantmentCategory() {
        super((IDrawable)JEIConfig.getJeiHelpers().getGuiHelper().createDrawable(Resources.Gui.Jei.TABS, 32, 0, 16, 16));
    }
    
    @Nonnull
    public String getUid() {
        return "jeresources.enchantment";
    }
    
    @Nonnull
    public String getTitle() {
        return TranslationHelper.translateToLocal("jer.enchantments.title");
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)Resources.Gui.Jei.ENCHANTMENT;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final EnchantmentWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 12, 11);
        recipeLayout.getItemStacks().set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
    }
}
