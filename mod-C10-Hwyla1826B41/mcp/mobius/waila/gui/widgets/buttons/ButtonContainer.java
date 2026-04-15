// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets.buttons;

import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.widgets.WidgetGeometry;
import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.widgets.LayoutBase;
import mcp.mobius.waila.gui.interfaces.IWidget;
import mcp.mobius.waila.gui.widgets.WidgetBase;

public class ButtonContainer extends WidgetBase
{
    private int nButtons;
    private int columns;
    private int buttonSize;
    private double spacing;
    
    public ButtonContainer(final IWidget parent, final int columns, final int buttonSize, final double spacing) {
        super(parent);
        this.nButtons = 0;
        this.columns = columns;
        this.spacing = spacing;
        this.buttonSize = buttonSize;
    }
    
    public void addButton(final ButtonBase button) {
        final String buttonName = String.format("Button_%d", this.nButtons);
        final String layoutName = String.format("Layout_%d", this.nButtons);
        final String layoutLabelName = String.format("LayoutLabel_%d", this.nButtons);
        final String labelName = String.format("Label_%d", this.nButtons);
        this.addWidget(layoutName, new LayoutBase(this));
        this.addWidget(layoutLabelName, new LayoutBase(this));
        final int column = this.nButtons % this.columns;
        final int row = this.nButtons / this.columns;
        final double sizeColumn = 100.0 / this.columns;
        this.getWidget(layoutName).setGeometry(new WidgetGeometry(sizeColumn * column, this.spacing * row, sizeColumn, this.spacing, CType.REL_X, CType.REL_X, WAlign.LEFT, WAlign.TOP));
        this.getWidget(layoutName).addWidget(buttonName, button);
        this.getWidget(layoutName).getWidget(buttonName).setGeometry(new WidgetGeometry(50.0, 50.0, this.buttonSize, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
        ++this.nButtons;
    }
    
    @Override
    public void draw(final Point pos) {
    }
}
