// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.server;

import crafttweaker.api.event.PlayerLoggedOutEvent;
import crafttweaker.CrafttweakerImplementationAPI;
import crafttweaker.api.event.IEventHandle;
import crafttweaker.api.event.PlayerLoggedInEvent;
import crafttweaker.util.IEventHandler;

public abstract class AbstractServer implements IServer
{
    @Override
    public final IEventHandle onPlayerLoggedIn(final IEventHandler<PlayerLoggedInEvent> ev) {
        return CrafttweakerImplementationAPI.events.onPlayerLoggedIn(ev);
    }
    
    @Override
    public final IEventHandle onPlayerLoggedOut(final IEventHandler<PlayerLoggedOutEvent> ev) {
        return CrafttweakerImplementationAPI.events.onPlayerLoggedOut(ev);
    }
}
