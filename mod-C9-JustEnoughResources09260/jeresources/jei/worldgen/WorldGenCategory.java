// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.worldgen;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import jeresources.util.RenderHelper;
import net.minecraft.client.Minecraft;
import jeresources.util.TranslationHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import jeresources.reference.Resources;
import jeresources.jei.JEIConfig;
import jeresources.jei.BlankJEIRecipeCategory;

public class WorldGenCategory extends BlankJEIRecipeCategory<WorldGenWrapper>
{
    protected static final int X_ITEM = 5;
    protected static final int Y_ITEM = 21;
    protected static final int X_DROP_ITEM = 5;
    protected static final int Y_DROP_ITEM = 66;
    private static final int DROP_ITEM_COUNT = 8;
    
    public WorldGenCategory() {
        super((IDrawable)JEIConfig.getJeiHelpers().getGuiHelper().createDrawable(Resources.Gui.Jei.TABS, 32, 16, 16, 16));
    }
    
    @Nonnull
    public String getUid() {
        return "jeresources.worldgen";
    }
    
    @Nonnull
    public String getTitle() {
        return TranslationHelper.translateToLocal("jer.worldgen.title");
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)Resources.Gui.Jei.WORLD_GEN;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        RenderHelper.drawLine(29.0, 52.0, 157.0, 52.0, -7829368);
        RenderHelper.drawLine(29.0, 52.0, 29.0, 12.0, -7829368);
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final WorldGenWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, false, 5, 21);
        for (int i = 0; i < 8; ++i) {
            recipeLayout.getItemStacks().init(i + 1, false, 5 + i * 18, 66);
        }
        recipeLayout.getItemStacks().addTooltipCallback((ITooltipCallback)recipeWrapper);
        recipeLayout.getItemStacks().set(0, recipeWrapper.getBlock());
        for (int i = 0; i < Math.min(8, recipeWrapper.getDrops().size()); ++i) {
            recipeLayout.getItemStacks().set(i + 1, (ItemStack)recipeWrapper.getDrops().get(i));
        }
    }
}
