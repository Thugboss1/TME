// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes.jei;

import forestry.core.utils.Translator;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class ForestryRecipeCategory<T extends IRecipeWrapper> implements IRecipeCategory<T>
{
    private final IDrawable background;
    private final String localizedName;
    
    public ForestryRecipeCategory(final IDrawable background, final String unlocalizedName) {
        this.background = background;
        this.localizedName = Translator.translateToLocal(unlocalizedName);
    }
    
    public String getTitle() {
        return this.localizedName;
    }
    
    public String getModName() {
        return "Forestry";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
}
