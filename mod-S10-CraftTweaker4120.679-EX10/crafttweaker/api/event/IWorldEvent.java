// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.world.IWorld;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.IWorldEvent")
@ZenRegister
public interface IWorldEvent
{
    @ZenMethod
    @ZenGetter("world")
    default IWorld getWorld() {
        CraftTweakerAPI.logError("Default method IWorldEvent#getWorld is not overwritten in " + this.getClass() + " please report to the author!");
        return null;
    }
}
