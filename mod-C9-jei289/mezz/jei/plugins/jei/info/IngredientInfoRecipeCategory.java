// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.info;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import mezz.jei.util.Translator;
import mezz.jei.gui.GuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class IngredientInfoRecipeCategory implements IRecipeCategory<IngredientInfoRecipe>
{
    public static final int recipeWidth = 160;
    public static final int recipeHeight = 125;
    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotBackground;
    private final String localizedName;
    
    public IngredientInfoRecipeCategory(final GuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(160, 125);
        this.icon = guiHelper.getInfoIcon();
        this.slotBackground = guiHelper.getSlotDrawable();
        this.localizedName = Translator.translateToLocal("gui.jei.category.itemInformation");
    }
    
    @Override
    public String getUid() {
        return "jei.information";
    }
    
    @Override
    public String getTitle() {
        return this.localizedName;
    }
    
    @Override
    public String getModName() {
        return "Just Enough Items";
    }
    
    @Nullable
    @Override
    public IDrawable getIcon() {
        return this.icon;
    }
    
    @Override
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final IngredientInfoRecipe recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final int xPos = 71;
        guiItemStacks.init(0, true, xPos, 0);
        guiItemStacks.setBackground(0, this.slotBackground);
        guiItemStacks.set(ingredients);
        final IGuiFluidStackGroup guiFluidStackGroup = recipeLayout.getFluidStacks();
        guiFluidStackGroup.init(0, true, xPos + 1, 1);
        guiFluidStackGroup.set(ingredients);
    }
}
