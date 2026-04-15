// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMethod;
import java.util.List;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IBlockPattern")
@ZenRegister
public interface IBlockPattern
{
    @ZenMethod("blocks")
    List<IBlock> getBlocks();
    
    @ZenOperator(OperatorType.CONTAINS)
    boolean matches(final IBlock p0);
    
    @ZenOperator(OperatorType.OR)
    IBlockPattern or(final IBlockPattern p0);
    
    @ZenGetter("displayName")
    String getDisplayName();
}
