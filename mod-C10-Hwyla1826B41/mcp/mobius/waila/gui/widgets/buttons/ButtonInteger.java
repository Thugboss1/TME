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

public class ButtonInteger extends ButtonBase
{
    protected int state;
    protected int nStates;
    
    public ButtonInteger(final IWidget parent, final String... texts) {
        super(parent);
        this.state = 0;
        this.nStates = texts.length;
        for (int i = 0; i < texts.length; ++i) {
            final String labelName = String.format("Label_%d", i);
            this.addWidget(labelName, new LabelFixedFont(this, texts[i]));
            this.getWidget(labelName).hide();
            this.getWidget(labelName).setGeometry(new WidgetGeometry(50.0, 50.0, 100.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
        }
        this.getWidget("Label_0").show();
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        super.onMouseClick(event);
        if (event.button == 0) {
            ++this.state;
        }
        if (this.state >= this.nStates) {
            this.state = 0;
        }
        for (int i = 0; i < this.nStates; ++i) {
            this.getWidget(String.format("Label_%d", i)).hide();
        }
        this.getWidget(String.format("Label_%d", this.state)).show();
    }
}
