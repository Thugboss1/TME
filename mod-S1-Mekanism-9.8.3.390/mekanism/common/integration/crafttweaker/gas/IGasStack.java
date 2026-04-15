// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.gas;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.item.IIngredient;

@ZenClass("mod.mekanism.gas.IGasStack")
@ZenRegister
public interface IGasStack extends IIngredient
{
    @ZenGetter("definition")
    IGasDefinition getDefinition();
    
    @ZenGetter("NAME")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
    
    @ZenOperator(OperatorType.MUL)
    @ZenMethod
    IGasStack withAmount(final int p0);
}
