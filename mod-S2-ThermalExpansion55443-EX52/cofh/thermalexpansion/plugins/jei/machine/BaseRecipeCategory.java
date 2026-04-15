// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class BaseRecipeCategory<T extends IRecipeWrapper> implements IRecipeCategory<T>
{
    protected IDrawableStatic background;
    protected IDrawableStatic energyMeter;
    protected IDrawableStatic icon;
    protected String localizedName;
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    public String getModName() {
        return "Thermal Expansion";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return (IDrawable)this.background;
    }
    
    @Nullable
    public IDrawable getIcon() {
        return (IDrawable)this.icon;
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Collections.emptyList();
    }
}
