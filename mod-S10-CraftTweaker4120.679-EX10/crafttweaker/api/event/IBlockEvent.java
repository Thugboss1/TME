// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.block.IBlock;
import crafttweaker.api.block.IBlockState;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IWorld;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IBlockEvent")
@ZenRegister
public interface IBlockEvent extends IEventPositionable, IWorldEvent
{
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("blockState")
    IBlockState getBlockState();
    
    @ZenGetter("block")
    default IBlock getBlock() {
        return this.getWorld().getBlock(this.getPosition());
    }
}
