// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.integration.jei.helper;

import javax.annotation.Nullable;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;
import me.bob302.modulardecorations.common.integration.jei.ingredient.Animation;

public class AnimationHelper<T extends Animation> implements IIngredientHelper<T>
{
    @Nullable
    public T getMatch(final Iterable<T> ingredients, final T ingredientToMatch) {
        final Iterator<T> iterator = ingredients.iterator();
        if (iterator.hasNext()) {
            final T ingredient = iterator.next();
            return ingredient;
        }
        return null;
    }
    
    public String getDisplayName(final T ingredient) {
        return "Animation";
    }
    
    public String getUniqueId(final T ingredient) {
        return "animation";
    }
    
    public String getWildcardId(final T ingredient) {
        return "animation";
    }
    
    public String getModId(final T ingredient) {
        return "modulardecorations";
    }
    
    public String getResourceId(final T ingredient) {
        return "modulardecorations:block/modular_lamp_on";
    }
    
    public T copyIngredient(final T ingredient) {
        return ingredient;
    }
    
    public String getErrorInfo(@Nullable final T ingredient) {
        return null;
    }
}
