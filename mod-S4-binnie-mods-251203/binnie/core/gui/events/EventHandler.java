// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.events;

import javax.annotation.Nullable;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.api.gui.events.OnEventHandler;
import binnie.core.api.gui.events.Event;

public final class EventHandler<E extends Event>
{
    private final OnEventHandler<E> onEventHandler;
    private final Class<? super E> eventClass;
    private final EventHandlerOrigin origin;
    @Nullable
    private final IWidget relative;
    
    public EventHandler(final Class<? super E> eventClass, final OnEventHandler<E> onEventHandler) {
        this.origin = EventHandlerOrigin.ANY;
        this.relative = null;
        this.eventClass = eventClass;
        this.onEventHandler = onEventHandler;
    }
    
    public EventHandler(final Class<? super E> eventClass, final EventHandlerOrigin origin, final IWidget relative, final OnEventHandler<E> onEventHandler) {
        this.origin = origin;
        this.relative = relative;
        this.eventClass = eventClass;
        this.onEventHandler = onEventHandler;
    }
    
    public final void onEvent(final E event) {
        this.onEventHandler.onEvent(event);
    }
    
    public final boolean handles(final Event event) {
        final boolean instance = this.eventClass.isInstance(event);
        return instance && this.origin.isOrigin(event.getOrigin(), this.relative);
    }
}
