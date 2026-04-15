// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.block.IBlock;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.block.IBlockState;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.PlayerBreakSpeedEvent")
@ZenRegister
public interface PlayerBreakSpeedEvent extends IPlayerEvent, IEventPositionable, IEventCancelable
{
    @ZenGetter("blockState")
    IBlockState getBlockState();
    
    @ZenGetter("block")
    default IBlock getBlock() {
        return this.getBlockState().getBlock();
    }
    
    @ZenGetter("originalSpeed")
    float getOriginalSpeed();
    
    @ZenGetter("newSpeed")
    float getNewSpeed();
    
    @ZenSetter("newSpeed")
    void setNewSpeed(final float p0);
}
