// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.helpers;

import mekanism.api.gas.GasRegistry;
import mekanism.api.gas.GasStack;
import crafttweaker.api.item.IngredientAny;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.api.item.IIngredient;

public class GasHelper
{
    private GasHelper() {
    }
    
    public static boolean matches(final IIngredient ingredient, final IGasStack gasStack) {
        return ingredient != null && (ingredient == IngredientAny.INSTANCE || (ingredient instanceof IGasStack && toGas((IGasStack)ingredient).isGasEqual(toGas(gasStack))));
    }
    
    public static GasStack toGas(final IGasStack iStack) {
        return (iStack == null) ? null : new GasStack(GasRegistry.getGas(iStack.getName()), iStack.getAmount());
    }
    
    public static GasStack[] toGases(final IGasStack[] iStack) {
        final GasStack[] stack = new GasStack[iStack.length];
        for (int i = 0; i < stack.length; ++i) {
            stack[i] = toGas(iStack[i]);
        }
        return stack;
    }
}
