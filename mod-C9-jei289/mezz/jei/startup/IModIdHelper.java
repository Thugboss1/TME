// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import java.util.List;
import mezz.jei.api.ingredients.IIngredientHelper;
import javax.annotation.Nullable;

public interface IModIdHelper
{
    String getModNameForModId(final String p0);
    
    @Nullable
    String getFormattedModNameForModId(final String p0);
    
     <T> String getModNameForIngredient(final T p0, final IIngredientHelper<T> p1);
    
     <T> List<String> addModNameToIngredientTooltip(final List<String> p0, final T p1, final IIngredientHelper<T> p2);
    
    @Nullable
    String getModNameTooltipFormatting();
}
