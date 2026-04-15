// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.ingredients.IIngredientRenderer;
import java.util.Map;
import javax.annotation.Nullable;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;

public interface IGuiIngredientGroup<T>
{
    void set(final IIngredients p0);
    
    void set(final int p0, @Nullable final List<T> p1);
    
    void set(final int p0, @Nullable final T p1);
    
    void setBackground(final int p0, final IDrawable p1);
    
    void addTooltipCallback(final ITooltipCallback<T> p0);
    
    Map<Integer, ? extends IGuiIngredient<T>> getGuiIngredients();
    
    void init(final int p0, final boolean p1, final int p2, final int p3);
    
    void init(final int p0, final boolean p1, final IIngredientRenderer<T> p2, final int p3, final int p4, final int p5, final int p6, final int p7, final int p8);
    
    void setOverrideDisplayFocus(@Nullable final IFocus<T> p0);
}
