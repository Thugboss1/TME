// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei;

import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class BlankJEIRecipeCategory<T extends IRecipeWrapper> implements IRecipeCategory<T>
{
    private final IDrawable icon;
    
    protected BlankJEIRecipeCategory(final IDrawable icon) {
        this.icon = icon;
    }
    
    public String getModName() {
        return "Just Enough Resources";
    }
    
    @Nullable
    public IDrawable getIcon() {
        return this.icon;
    }
}
