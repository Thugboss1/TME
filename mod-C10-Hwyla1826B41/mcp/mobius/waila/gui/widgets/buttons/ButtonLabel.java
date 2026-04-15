// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets.buttons;

import mcp.mobius.waila.gui.events.MouseEvent;
import mcp.mobius.waila.gui.widgets.WidgetGeometry;
import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.widgets.LabelFixedFont;
import mcp.mobius.waila.gui.interfaces.IWidget;

public class ButtonLabel extends ButtonBase
{
    public ButtonLabel(final IWidget parent, final String text) {
        super(parent);
        this.addWidget("Label", new LabelFixedFont(this, text));
        this.getWidget("Label").setGeometry(new WidgetGeometry(50.0, 50.0, 100.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        super.onMouseClick(event);
    }
}
