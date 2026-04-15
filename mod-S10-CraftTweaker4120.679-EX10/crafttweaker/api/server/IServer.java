// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.server;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.command.ICommandManager;
import crafttweaker.api.event.PlayerLoggedOutEvent;
import crafttweaker.api.event.IEventHandle;
import crafttweaker.api.event.PlayerLoggedInEvent;
import crafttweaker.util.IEventHandler;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.command.ICommandSender;

@ZenClass("crafttweaker.server.IServer")
@ZenRegister
public interface IServer extends ICommandSender
{
    @ZenMethod
    boolean isOp(final IPlayer p0);
    
    @ZenMethod
    IEventHandle onPlayerLoggedIn(final IEventHandler<PlayerLoggedInEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerLoggedOut(final IEventHandler<PlayerLoggedOutEvent> p0);
    
    @ZenGetter("commandManager")
    ICommandManager getCommandManager();
    
    Object getInternal();
}
