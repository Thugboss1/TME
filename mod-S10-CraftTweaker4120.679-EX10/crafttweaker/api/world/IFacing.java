// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.world.IFacing")
@ZenRegister
public interface IFacing
{
    @ZenMethod
    @ZenGetter("opposite")
    IFacing opposite();
    
    @ZenGetter("name")
    @ZenMethod
    String getName();
    
    Object getInternal();
    
    @ZenOperator(OperatorType.COMPARE)
    @ZenMethod
    int compare(final IFacing p0);
    
    @ZenMethod
    @ZenGetter("rotateY")
    IFacing rotateY();
}
