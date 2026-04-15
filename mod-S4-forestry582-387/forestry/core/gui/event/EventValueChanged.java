// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.event;

import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import forestry.api.gui.events.GuiElementEvent;

public class EventValueChanged<V> extends GuiElementEvent
{
    @Nullable
    private final V value;
    
    public EventValueChanged(final IGuiElement origin, final V value) {
        super(origin);
        this.value = value;
    }
    
    @Nullable
    public V getValue() {
        return this.value;
    }
}
