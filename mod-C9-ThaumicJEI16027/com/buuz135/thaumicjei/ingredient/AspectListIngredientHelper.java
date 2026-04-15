// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.ingredient;

import java.util.Arrays;
import java.awt.Color;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import thaumcraft.api.aspects.AspectList;
import mezz.jei.api.ingredients.IIngredientHelper;

public class AspectListIngredientHelper implements IIngredientHelper<AspectList>
{
    public List<AspectList> expandSubtypes(final List<AspectList> ingredients) {
        return ingredients;
    }
    
    @Nullable
    public AspectList getMatch(final Iterable<AspectList> ingredients, final AspectList ingredientToMatch) {
        for (final AspectList list : ingredients) {
            if (list.getAspects()[0].getName().equalsIgnoreCase(ingredientToMatch.getAspects()[0].getName())) {
                return list;
            }
        }
        return null;
    }
    
    public String getDisplayName(final AspectList ingredient) {
        return ingredient.getAspects()[0].getName();
    }
    
    public String getUniqueId(final AspectList ingredient) {
        return ingredient.getAspects()[0].getName();
    }
    
    public String getWildcardId(final AspectList ingredient) {
        return "/";
    }
    
    public String getModId(final AspectList ingredient) {
        return "thaumcraft";
    }
    
    public Iterable<Color> getColors(final AspectList ingredient) {
        return Arrays.asList(new Color(ingredient.getAspects()[0].getColor()));
    }
    
    public String getResourceId(final AspectList ingredient) {
        return ingredient.getAspects()[0].getName();
    }
    
    public AspectList copyIngredient(final AspectList ingredient) {
        return ingredient;
    }
    
    public String getErrorInfo(final AspectList ingredient) {
        return "";
    }
}
