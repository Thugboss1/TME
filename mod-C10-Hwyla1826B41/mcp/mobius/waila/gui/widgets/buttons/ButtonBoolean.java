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

public class ButtonBoolean extends ButtonBase
{
    protected boolean state;
    
    public ButtonBoolean(final IWidget parent, final String textFalse, final String textTrue) {
        super(parent);
        this.state = false;
        this.addWidget("LabelFalse", new LabelFixedFont(this, textFalse));
        this.getWidget("LabelFalse").setGeometry(new WidgetGeometry(50.0, 50.0, 100.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
        this.addWidget("LabelTrue", new LabelFixedFont(this, textTrue));
        this.getWidget("LabelTrue").hide();
        this.getWidget("LabelTrue").setGeometry(new WidgetGeometry(50.0, 50.0, 100.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        super.onMouseClick(event);
        if (event.button == 0) {
            this.state = !this.state;
        }
        if (this.state) {
            this.getWidget("LabelTrue").show();
            this.getWidget("LabelFalse").hide();
        }
        else {
            this.getWidget("LabelTrue").hide();
            this.getWidget("LabelFalse").show();
        }
    }
}
