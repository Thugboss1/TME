// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.furnace;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.util.Translator;
import mezz.jei.config.Constants;
import mezz.jei.api.IGuiHelper;
import mezz.jei.gui.GuiHelper;
import mezz.jei.api.gui.IDrawableStatic;

public class FurnaceFuelCategory extends FurnaceRecipeCategory<FuelRecipe>
{
    private final IDrawableStatic background;
    private final IDrawableStatic flameTransparentBackground;
    private final String localizedName;
    
    public FurnaceFuelCategory(final GuiHelper guiHelper) {
        super(guiHelper);
        this.background = guiHelper.drawableBuilder(Constants.RECIPE_GUI_VANILLA, 0, 134, 18, 34).addPadding(0, 0, 0, 88).build();
        this.flameTransparentBackground = guiHelper.getFlameIcon();
        this.localizedName = Translator.translateToLocal("gui.jei.category.fuel");
    }
    
    @Override
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Override
    public String getUid() {
        return "minecraft.fuel";
    }
    
    @Override
    public String getTitle() {
        return this.localizedName;
    }
    
    @Override
    public String getModName() {
        return "Minecraft";
    }
    
    @Nullable
    @Override
    public IDrawable getIcon() {
        return this.flameTransparentBackground;
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final FuelRecipe recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(1, true, 0, 16);
        guiItemStacks.set(ingredients);
    }
}
