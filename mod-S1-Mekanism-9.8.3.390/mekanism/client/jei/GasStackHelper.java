// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei;

import mekanism.api.gas.Gas;
import com.google.common.base.MoreObjects;
import java.util.Collections;
import java.awt.Color;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import mekanism.api.gas.GasStack;
import mezz.jei.api.ingredients.IIngredientHelper;

public class GasStackHelper implements IIngredientHelper<GasStack>
{
    public List<GasStack> expandSubtypes(final List<GasStack> contained) {
        return contained;
    }
    
    @Nullable
    public GasStack getMatch(final Iterable<GasStack> ingredients, final GasStack toMatch) {
        for (final GasStack stack : ingredients) {
            if (toMatch.getGas() == stack.getGas()) {
                return stack;
            }
        }
        return null;
    }
    
    public String getDisplayName(final GasStack ingredient) {
        return ingredient.getGas().getLocalizedName();
    }
    
    public String getUniqueId(final GasStack ingredient) {
        return "gas:" + ingredient.getGas().getName();
    }
    
    public String getWildcardId(final GasStack ingredient) {
        return this.getUniqueId(ingredient);
    }
    
    public String getModId(final GasStack ingredient) {
        return ingredient.getGas().getIcon().func_110624_b();
    }
    
    public Iterable<Color> getColors(final GasStack ingredient) {
        return (Iterable<Color>)Collections.emptyList();
    }
    
    public String getResourceId(final GasStack ingredient) {
        return ingredient.getGas().getTranslationKey();
    }
    
    public GasStack copyIngredient(final GasStack ingredient) {
        return ingredient.copy();
    }
    
    public String getErrorInfo(@Nullable final GasStack ingredient) {
        final MoreObjects.ToStringHelper toStringHelper = MoreObjects.toStringHelper((Class)GasStack.class);
        final Gas gas = (ingredient == null) ? null : ingredient.getGas();
        toStringHelper.add("Gas", (Object)((gas != null) ? gas.getLocalizedName() : "null"));
        if (ingredient != null) {
            toStringHelper.add("Amount", ingredient.amount);
        }
        return toStringHelper.toString();
    }
}
