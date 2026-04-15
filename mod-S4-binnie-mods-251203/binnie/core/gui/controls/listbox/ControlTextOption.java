// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls.listbox;

import binnie.core.gui.events.EventWidget;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.controls.ControlText;

public class ControlTextOption<T> extends ControlOption<T>
{
    protected ControlText textWidget;
    
    public ControlTextOption(final ControlList<T> controlList, final T option, final String optionName, final int y) {
        super(controlList, option, y);
        this.textWidget = null;
        this.textWidget = new ControlText(this, this.getArea(), optionName, TextJustification.MIDDLE_CENTER);
        this.addSelfEventHandler(EventWidget.ChangeColour.class, event -> this.textWidget.setColor(this.getColor()));
    }
    
    public ControlTextOption(final ControlList<T> controlList, final T option, final int y) {
        this((ControlList<Object>)controlList, option, option.toString(), y);
    }
    
    public String getText() {
        return this.textWidget.getValue();
    }
}
