// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block.expand;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.mc1120.brackets.BracketHandlerBlockState;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.block.IBlockState")
@ZenRegister
public class ExpandBlockState
{
    @ZenMethodStatic
    public static IBlockState getBlockState(final String blockname, final String... properties) {
        return BracketHandlerBlockState.getBlockState(blockname, String.join(":", (CharSequence[])properties));
    }
}
