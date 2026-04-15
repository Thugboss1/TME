// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.block.IBlock;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.CropGrowPostEvent")
@ZenRegister
public interface CropGrowPostEvent extends IBlockEvent
{
    @ZenGetter("originalBlockState")
    IBlockState getOriginalBlockState();
    
    @ZenGetter("originalBlock")
    default IBlock getOriginalBlock() {
        return this.getOriginalBlockState().getBlock();
    }
}
