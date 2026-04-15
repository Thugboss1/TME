// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.liquid;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.api.liquid.WeightedLiquidStack;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenExpansion;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenExpansion("crafttweaker.liquid.ILiquidStack")
public class ExpandLiquidStack
{
    @ZenOperator(OperatorType.MOD)
    public static WeightedLiquidStack percent(final ILiquidStack thisStack, final float p) {
        return new WeightedLiquidStack(thisStack, p * 0.01f);
    }
    
    @ZenMethod
    public static WeightedLiquidStack weight(final ILiquidStack thisStack, final float p) {
        return new WeightedLiquidStack(thisStack, p);
    }
}
