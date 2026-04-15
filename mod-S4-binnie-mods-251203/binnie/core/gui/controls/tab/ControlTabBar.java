// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls.tab;

import binnie.core.api.gui.events.Event;
import java.util.Iterator;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.gui.events.EventValueChanged;
import com.google.common.collect.Iterables;
import java.util.Collection;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlTabBar<T> extends Control implements IControlValue<T>
{
    private T value;
    private final Alignment alignment;
    
    public ControlTabBar(final IWidget parent, final int x, final int y, final int width, final int height, final Alignment alignment, final Collection<T> values) {
        this(parent, x, y, width, height, alignment, Iterables.get((Iterable)values, 0));
        this.setValues(values, ControlTab::new);
    }
    
    public ControlTabBar(final IWidget parent, final int x, final int y, final int width, final int height, final Alignment alignment, final Collection<T> values, final ITabCreator<T> tabCreator) {
        this(parent, x, y, width, height, alignment, Iterables.get((Iterable)values, 0));
        this.setValues(values, tabCreator);
    }
    
    public ControlTabBar(final IWidget parent, final int x, final int y, final int width, final int height, final Alignment alignment, final T value) {
        super(parent, x, y, width, height);
        this.value = value;
        this.alignment = alignment;
        this.addEventHandler(EventValueChanged.class, EventHandlerOrigin.DIRECT_CHILD, this, event -> this.setValue(event.getValue()));
    }
    
    private void setValues(final Collection<T> values, final ITabCreator<T> tabCreator) {
        this.deleteAllChildren();
        final float length = (float)values.size();
        int tabDimension = (int)(this.getSize().yPos() / length);
        if (this.alignment == Alignment.TOP || this.alignment == Alignment.BOTTOM) {
            tabDimension = (int)(this.getSize().xPos() / length);
        }
        int j = 0;
        for (final T value : values) {
            if (this.alignment == Alignment.TOP || this.alignment == Alignment.BOTTOM) {
                final ControlTab<T> tab = tabCreator.createTab(j * tabDimension, 0, tabDimension, this.getSize().yPos(), value);
                tab.setTabBar(this);
            }
            else {
                final ControlTab<T> tab = tabCreator.createTab(0, j * tabDimension, this.getSize().xPos(), tabDimension, value);
                tab.setTabBar(this);
            }
            ++j;
        }
    }
    
    @Override
    public T getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final T value) {
        final boolean change = this.value != value;
        this.value = value;
        if (change) {
            this.callEvent(new EventValueChanged<Object>(this, value));
        }
    }
    
    public Alignment getDirection() {
        return this.alignment;
    }
    
    public interface ITabCreator<T>
    {
        ControlTab<T> createTab(final int p0, final int p1, final int p2, final int p3, final T p4);
    }
}
