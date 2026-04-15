// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.anvil;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import mezz.jei.config.Constants;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class AnvilRecipeCategory implements IRecipeCategory<AnvilRecipeWrapper>
{
    private final IDrawable background;
    private final IDrawable icon;
    
    public AnvilRecipeCategory(final IGuiHelper guiHelper) {
        this.background = guiHelper.drawableBuilder(Constants.RECIPE_GUI_VANILLA, 0, 168, 125, 18).addPadding(0, 20, 0, 0).build();
        this.icon = guiHelper.createDrawableIngredient(new ItemStack(Blocks.field_150467_bQ));
    }
    
    @Override
    public String getUid() {
        return "minecraft.anvil";
    }
    
    @Override
    public String getTitle() {
        return Blocks.field_150467_bQ.func_149732_F();
    }
    
    @Override
    public String getModName() {
        return "Minecraft";
    }
    
    @Override
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Override
    public IDrawable getIcon() {
        return this.icon;
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final AnvilRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 0);
        guiItemStacks.init(1, true, 49, 0);
        guiItemStacks.init(2, false, 107, 0);
        guiItemStacks.set(ingredients);
        final AnvilRecipeDisplayData displayData = AnvilRecipeDataCache.getDisplayData(recipeWrapper);
        displayData.setCurrentIngredients(guiItemStacks.getGuiIngredients());
    }
}
