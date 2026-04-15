// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.liquid;

import crafttweaker.api.block.IBlock;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.liquid.ILiquidDefinition")
@ZenRegister
public interface ILiquidDefinition
{
    @ZenOperator(OperatorType.MUL)
    ILiquidStack asStack(final int p0);
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
    
    @ZenGetter("luminosity")
    int getLuminosity();
    
    @ZenSetter("luminosity")
    void setLuminosity(final int p0);
    
    @ZenGetter("density")
    int getDensity();
    
    @ZenSetter("density")
    void setDensity(final int p0);
    
    @ZenGetter("temperature")
    int getTemperature();
    
    @ZenSetter("temperature")
    void setTemperature(final int p0);
    
    @ZenGetter("viscosity")
    int getViscosity();
    
    @ZenSetter("viscosity")
    void setViscosity(final int p0);
    
    @ZenGetter("gaseous")
    boolean isGaseous();
    
    @ZenSetter("gaseous")
    void setGaseous(final boolean p0);
    
    @ZenGetter("block")
    IBlock getBlock();
    
    Object getInternal();
}
