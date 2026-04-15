// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlock;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IWorld;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerBonemealEvent")
@ZenRegister
public interface PlayerBonemealEvent extends IEventCancelable, IPlayerEvent, IProcessableEvent, IEventPositionable
{
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("block")
    IBlock getBlock();
    
    @ZenGetter("blockState")
    IBlockState getBlockState();
    
    @ZenGetter("dimension")
    int getDimension();
    
    @ZenGetter("item")
    IItemStack getItem();
}
