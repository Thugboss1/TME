// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IEventPositionable")
@ZenRegister
public interface IEventPositionable
{
    @ZenGetter("position")
    IBlockPos getPosition();
    
    @ZenGetter("x")
    default int getX() {
        return this.getPosition().getX();
    }
    
    @ZenGetter("y")
    default int getY() {
        return this.getPosition().getY();
    }
    
    @ZenGetter("z")
    default int getZ() {
        return this.getPosition().getZ();
    }
}
