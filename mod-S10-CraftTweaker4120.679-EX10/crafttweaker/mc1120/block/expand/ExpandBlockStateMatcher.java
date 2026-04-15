// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block.expand;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.block.BlockStateMatcher;
import crafttweaker.api.block.IBlockStateMatcher;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.block.IBlockStateMatcher")
@ZenRegister
public class ExpandBlockStateMatcher
{
    @ZenMethodStatic
    public static IBlockStateMatcher create(final IBlockState... blockStates) {
        return BlockStateMatcher.create(blockStates);
    }
}
