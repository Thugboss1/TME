// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import java.util.Map;
import java.util.List;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IWorld;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IBlockState")
@ZenRegister
public interface IBlockState extends IBlockProperties, IBlockStateMatcher
{
    @ZenMethod
    @ZenGetter("block")
    IBlock getBlock();
    
    @ZenMethod
    @ZenGetter("meta")
    int getMeta();
    
    @ZenMethod
    boolean isReplaceable(final IWorld p0, final IBlockPos p1);
    
    @ZenMethod
    @ZenOperator(OperatorType.COMPARE)
    int compare(final IBlockState p0);
    
    @ZenMethod
    IBlockState withProperty(final String p0, final String p1);
    
    @ZenMethod
    List<String> getPropertyNames();
    
    @ZenMethod
    String getPropertyValue(final String p0);
    
    @ZenMethod
    List<String> getAllowedValuesForProperty(final String p0);
    
    @ZenMethod
    Map<String, String> getProperties();
    
    @ZenMethod
    IBlockStateMatcher matchBlock();
}
