// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.liquid;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.item.IIngredient;

@ZenClass("crafttweaker.liquid.ILiquidStack")
@ZenRegister
public interface ILiquidStack extends IIngredient
{
    @ZenGetter("definition")
    ILiquidDefinition getDefinition();
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
    
    @ZenGetter("amount")
    int getAmount();
    
    @ZenGetter("luminosity")
    int getLuminosity();
    
    @ZenGetter("density")
    int getDensity();
    
    @ZenGetter("temperature")
    int getTemperature();
    
    @ZenGetter("viscosity")
    int getViscosity();
    
    @ZenGetter("gaseous")
    boolean isGaseous();
    
    @ZenGetter("tag")
    IData getTag();
    
    @ZenMethod
    ILiquidStack withTag(final IData p0);
    
    @ZenOperator(OperatorType.MUL)
    @ZenMethod
    ILiquidStack withAmount(final int p0);
    
    Object getInternal();
}
