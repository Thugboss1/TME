// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.recipe.IRecipeCategory;

class GrinderRecipeCategory implements IRecipeCategory<GrinderRecipeWrapper>, IRecipeCategoryRegistration
{
    public static final String UID = "appliedenergistics2.grinder";
    private final String localizedName;
    private final IDrawable background;
    
    public GrinderRecipeCategory(final IGuiHelper guiHelper) {
        this.localizedName = I18n.func_135052_a("tile.appliedenergistics2.grindstone.name", new Object[0]);
        final ResourceLocation location = new ResourceLocation("appliedenergistics2", "textures/guis/grinder.png");
        this.background = (IDrawable)guiHelper.createDrawable(location, 11, 16, 154, 64);
    }
    
    public String getModName() {
        return "Applied Energistics 2";
    }
    
    public String getUid() {
        return "appliedenergistics2.grinder";
    }
    
    public String getTitle() {
        return this.localizedName;
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final GrinderRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 0, 0);
        itemStacks.init(1, false, 100, 46);
        itemStacks.init(2, false, 118, 46);
        itemStacks.init(3, false, 136, 46);
        itemStacks.set(ingredients);
    }
    
    public void addRecipeCategories(final IRecipeCategory... recipeCategories) {
    }
    
    public IJeiHelpers getJeiHelpers() {
        return null;
    }
}
