// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import java.util.Collection;
import java.util.Iterator;
import forestry.api.gui.IWindowElement;
import forestry.api.gui.events.GuiElementEvent;
import forestry.api.gui.events.GuiEventDestination;
import forestry.core.gui.event.EventValueChanged;
import java.util.LinkedHashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import java.util.function.BiFunction;
import forestry.api.gui.IGuiElement;
import java.util.Map;
import forestry.core.gui.elements.layouts.VerticalLayout;

public class ElementList<V> extends VerticalLayout
{
    private final Map<V, IGuiElement> allOptions;
    private final Map<V, IGuiElement> visibleOptions;
    private final BiFunction<V, ElementList, IGuiElement> optionFactory;
    @Nullable
    private final V defaultValue;
    @Nullable
    private V value;
    @Nullable
    private Predicate<V> validator;
    
    public ElementList(final int xPos, final int yPos, final int width, final BiFunction<V, ElementList, IGuiElement> optionFactory, @Nullable final V defaultValue) {
        super(xPos, yPos, width);
        this.allOptions = new LinkedHashMap<V, IGuiElement>();
        this.visibleOptions = new LinkedHashMap<V, IGuiElement>();
        this.optionFactory = optionFactory;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }
    
    @Nullable
    public V getCurrentValue() {
        return this.value;
    }
    
    public void setCurrentValue(@Nullable final V value) {
        if (value == this.value) {
            return;
        }
        this.value = value;
        final IWindowElement window = this.getWindow();
        window.postEvent(new EventValueChanged<Object>(this, value), GuiEventDestination.ALL);
    }
    
    public void updateVisibleOptions() {
        this.elements.clear();
        this.setHeight(0);
        this.visibleOptions.clear();
        for (final Map.Entry<V, IGuiElement> entry : this.allOptions.entrySet()) {
            if (this.isVisible(entry.getKey())) {
                this.add(entry.getValue());
                this.visibleOptions.put(entry.getKey(), entry.getValue());
            }
            else {
                entry.getValue().setYPosition(0);
            }
        }
        this.setCurrentValue(this.getCurrentValue());
    }
    
    public boolean isVisible(final V value) {
        return this.validator == null || this.validator.test(value);
    }
    
    public void setValidator(final Predicate<V> validator) {
        if (this.validator != validator) {
            this.validator = validator;
            this.updateVisibleOptions();
        }
    }
    
    public int getIndexOf(@Nullable final V value) {
        if (value == null) {
            return -1;
        }
        int index = 0;
        for (final V option : this.getOptions()) {
            if (option.equals(value)) {
                return index;
            }
            ++index;
        }
        return -1;
    }
    
    public int getCurrentIndex() {
        return this.getIndexOf(this.getCurrentValue());
    }
    
    public void setIndex(final int currentIndex) {
        int index = 0;
        for (final V option : this.getOptions()) {
            if (index == currentIndex) {
                this.setCurrentValue(option);
                return;
            }
            ++index;
        }
        this.setCurrentValue(this.defaultValue);
    }
    
    public Collection<V> getOptions() {
        return this.visibleOptions.keySet();
    }
    
    public void setOptions(final Collection<V> options) {
        this.clear();
        this.allOptions.clear();
        for (final V option : options) {
            final IGuiElement element = this.optionFactory.apply(option, this);
            this.allOptions.put(option, element);
        }
        this.updateVisibleOptions();
    }
}
