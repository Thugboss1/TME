// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.preview;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.resources.I18n;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class CategoryStructurePreview implements IRecipeCategory<StructurePreviewWrapper>
{
    private final IDrawable background;
    private final String trTitle;
    
    public CategoryStructurePreview() {
        final ResourceLocation location = new ResourceLocation("modularmachinery", "textures/gui/guiblueprint.png");
        this.background = (IDrawable)ModIntegrationJEI.jeiHelpers.getGuiHelper().createDrawable(location, 4, 4, 168, 136, 6, 0, 0, 0);
        this.trTitle = I18n.func_135052_a("jei.category.preview", new Object[0]);
    }
    
    public String getUid() {
        return "modularmachinery.preview";
    }
    
    public String getTitle() {
        return this.trTitle;
    }
    
    public String getModName() {
        return "Modular Machinery";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final StructurePreviewWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup group = recipeLayout.getItemStacks();
        group.init(0, false, -999999, -999999);
        group.set(ingredients);
    }
}
