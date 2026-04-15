// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

import java.util.List;
import mezz.jei.api.recipe.IIngredientType;

public interface IIngredients
{
     <T> void setInput(final IIngredientType<T> p0, final T p1);
    
     <T> void setInputs(final IIngredientType<T> p0, final List<T> p1);
    
     <T> void setInputLists(final IIngredientType<T> p0, final List<List<T>> p1);
    
     <T> void setOutput(final IIngredientType<T> p0, final T p1);
    
     <T> void setOutputs(final IIngredientType<T> p0, final List<T> p1);
    
     <T> void setOutputLists(final IIngredientType<T> p0, final List<List<T>> p1);
    
     <T> List<List<T>> getInputs(final IIngredientType<T> p0);
    
     <T> List<List<T>> getOutputs(final IIngredientType<T> p0);
    
    @Deprecated
     <T> void setInput(final Class<? extends T> p0, final T p1);
    
    @Deprecated
     <T> void setInputs(final Class<? extends T> p0, final List<T> p1);
    
    @Deprecated
     <T> void setInputLists(final Class<? extends T> p0, final List<List<T>> p1);
    
    @Deprecated
     <T> void setOutput(final Class<? extends T> p0, final T p1);
    
    @Deprecated
     <T> void setOutputs(final Class<? extends T> p0, final List<T> p1);
    
    @Deprecated
     <T> void setOutputLists(final Class<? extends T> p0, final List<List<T>> p1);
    
    @Deprecated
     <T> List<List<T>> getInputs(final Class<? extends T> p0);
    
    @Deprecated
     <T> List<List<T>> getOutputs(final Class<? extends T> p0);
}
