// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.events;

import appeng.api.features.ILocatable;
import net.minecraftforge.fml.common.eventhandler.Event;

public class LocatableEventAnnounce extends Event
{
    public final ILocatable target;
    public final LocatableEvent change;
    
    public LocatableEventAnnounce(final ILocatable o, final LocatableEvent ev) {
        this.target = o;
        this.change = ev;
    }
    
    public enum LocatableEvent
    {
        REGISTER, 
        UNREGISTER;
    }
}
