// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.CraftTweakerAPI;
import java.util.Map;
import java.util.List;
import java.util.Collection;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IBlockStateMatcher")
@ZenRegister
public interface IBlockStateMatcher
{
    @ZenMethod
    @ZenOperator(OperatorType.CONTAINS)
    boolean matches(final IBlockState p0);
    
    @ZenOperator(OperatorType.OR)
    IBlockStateMatcher or(final IBlockStateMatcher p0);
    
    @ZenMethod
    Collection<IBlockState> getMatchingBlockStates();
    
    @Deprecated
    @ZenMethod
    IBlockStateMatcher allowValuesForProperty(final String p0, final String... p1);
    
    @ZenMethod
    IBlockStateMatcher withMatchedValuesForProperty(final String p0, final String... p1);
    
    @ZenMethod
    List<String> getMatchedValuesForProperty(final String p0);
    
    @ZenMethod
    Map<String, List<String>> getMatchedProperties();
    
    @ZenMethod
    boolean isCompound();
    
    @ZenGetter("commandString")
    default String toCommandString() {
        CraftTweakerAPI.logError(this.getClass() + " does not overwrite IBlockStateMatcher#toCommandString");
        return this.toString();
    }
}
