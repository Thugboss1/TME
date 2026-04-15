// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.furnace;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.util.Translator;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import mezz.jei.config.Constants;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;

public class FurnaceSmeltingCategory extends FurnaceRecipeCategory<SmeltingRecipe>
{
    private final IDrawable background;
    private final IDrawable icon;
    private final String localizedName;
    
    public FurnaceSmeltingCategory(final IGuiHelper guiHelper) {
        super(guiHelper);
        this.background = guiHelper.createDrawable(Constants.RECIPE_GUI_VANILLA, 0, 114, 82, 54);
        this.icon = guiHelper.createDrawableIngredient(new ItemStack(Blocks.field_150460_al));
        this.localizedName = Translator.translateToLocal("gui.jei.category.smelting");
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
    public void drawExtras(final Minecraft minecraft) {
        this.animatedFlame.draw(minecraft, 1, 20);
        this.arrow.draw(minecraft, 24, 18);
    }
    
    @Override
    public String getTitle() {
        return this.localizedName;
    }
    
    @Override
    public String getModName() {
        return "Minecraft";
    }
    
    @Override
    public String getUid() {
        return "minecraft.smelting";
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final SmeltingRecipe recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 0);
        guiItemStacks.init(2, false, 60, 18);
        guiItemStacks.set(ingredients);
    }
}
