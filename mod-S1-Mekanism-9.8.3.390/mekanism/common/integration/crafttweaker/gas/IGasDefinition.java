// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.gas;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mod.mekanism.gas.IGasDefinition")
@ZenRegister
public interface IGasDefinition
{
    @ZenOperator(OperatorType.MUL)
    IGasStack asStack(final int p0);
    
    @ZenGetter("NAME")
    String getName();
    
    @ZenGetter("displayName")
    String getDisplayName();
}
