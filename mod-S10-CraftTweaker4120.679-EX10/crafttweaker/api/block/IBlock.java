// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IBlock")
@ZenRegister
public interface IBlock extends IBlockPattern
{
    @ZenGetter("definition")
    IBlockDefinition getDefinition();
    
    @ZenGetter("meta")
    int getMeta();
    
    @ZenGetter("data")
    IData getTileData();
    
    @ZenGetter("fluid")
    ILiquidDefinition getFluid();
}
