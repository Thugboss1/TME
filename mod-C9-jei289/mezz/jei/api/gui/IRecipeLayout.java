// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import mezz.jei.api.recipe.IRecipeCategory;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IIngredientType;

public interface IRecipeLayout
{
    IGuiItemStackGroup getItemStacks();
    
    IGuiFluidStackGroup getFluidStacks();
    
     <T> IGuiIngredientGroup<T> getIngredientsGroup(final IIngredientType<T> p0);
    
    @Nullable
    IFocus<?> getFocus();
    
    IRecipeCategory<?> getRecipeCategory();
    
    void setRecipeTransferButton(final int p0, final int p1);
    
    void setShapeless();
    
    @Deprecated
     <T> IGuiIngredientGroup<T> getIngredientsGroup(final Class<T> p0);
}
