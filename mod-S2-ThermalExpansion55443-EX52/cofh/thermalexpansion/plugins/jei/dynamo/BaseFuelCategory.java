// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo;

import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.BlankRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class BaseFuelCategory<T extends IRecipeWrapper> extends BlankRecipeCategory<T> implements IRecipeCategory<T>
{
    protected IDrawableStatic background;
    protected IDrawableStatic energyMeter;
    protected IDrawableStatic durationEmpty;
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
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.energyMeter.draw(minecraft, 71, 7);
        this.durationEmpty.draw(minecraft, 34, 43);
    }
}
