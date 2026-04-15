// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

class InscriberRecipeCategory implements IRecipeCategory<InscriberRecipeWrapper>
{
    private static final int SLOT_INPUT_TOP = 0;
    private static final int SLOT_INPUT_MIDDLE = 1;
    private static final int SLOT_INPUT_BOTTOM = 2;
    private static final int SLOT_OUTPUT = 3;
    static final String UID = "appliedenergistics2.inscriber";
    private final IDrawable background;
    private final String localizedName;
    private final IDrawableAnimated progress;
    
    public InscriberRecipeCategory(final IGuiHelper guiHelper) {
        final ResourceLocation location = new ResourceLocation("appliedenergistics2", "textures/guis/inscriber.png");
        this.background = (IDrawable)guiHelper.createDrawable(location, 44, 15, 97, 64);
        this.localizedName = I18n.func_135052_a("tile.appliedenergistics2.inscriber.name", new Object[0]);
        final IDrawableStatic progressDrawable = guiHelper.createDrawable(location, 135, 177, 6, 18, 24, 0, 91, 0);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, 40, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public String getUid() {
        return "appliedenergistics2.inscriber";
    }
    
    public String getTitle() {
        return this.localizedName;
    }
    
    public String getModName() {
        return "Applied Energistics 2";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.progress.draw(minecraft);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final InscriberRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 0, 0);
        itemStacks.init(1, true, 18, 23);
        itemStacks.init(2, true, 0, 46);
        itemStacks.init(3, false, 68, 24);
        itemStacks.set(ingredients);
    }
}
