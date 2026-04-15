// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.testing;

import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.widgets.LabelFixedFont;
import mcp.mobius.waila.gui.widgets.WidgetGeometry;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.interfaces.IWidget;
import mcp.mobius.waila.gui.widgets.buttons.ButtonContainerLabel;
import net.minecraft.client.gui.GuiScreen;
import mcp.mobius.waila.gui.screens.ScreenBase;

public class ScreenTest2 extends ScreenBase
{
    public ScreenTest2(final GuiScreen parent) {
        super(parent);
        this.getRoot().addWidget("Buttons", new ButtonContainerLabel(this.getRoot(), 2, 100, 30.0));
        this.getRoot().getWidget("Buttons").setGeometry(new WidgetGeometry(0.0, 0.0, 100.0, 50.0, CType.RELXY, CType.RELXY));
        this.getRoot().addWidget("Text", new LabelFixedFont(this.getRoot(), "waila:textures/test.png"));
        this.getRoot().getWidget("Text").setGeometry(new WidgetGeometry(50.0, 10.0, 50.0, 50.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.TOP));
    }
}
