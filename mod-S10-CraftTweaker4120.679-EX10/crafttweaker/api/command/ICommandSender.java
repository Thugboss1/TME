// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.command;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.server.IServer;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.world.IBlockPos;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.command.ICommandSender")
@ZenRegister
public interface ICommandSender
{
    @ZenGetter("displayName")
    String getDisplayName();
    
    @ZenGetter("position")
    IBlockPos getPosition();
    
    @ZenGetter("world")
    IWorld getWorld();
    
    @ZenGetter("server")
    IServer getServer();
    
    @ZenMethod
    void sendMessage(final String p0);
    
    Object getInternal();
}
