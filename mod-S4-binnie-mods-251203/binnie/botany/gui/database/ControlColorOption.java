// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import binnie.core.gui.CraftGUI;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.gui.geometry.Point;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.genetics.IFlowerColor;
import binnie.core.gui.controls.listbox.ControlTextOption;

@SideOnly(Side.CLIENT)
public class ControlColorOption extends ControlTextOption<IFlowerColor>
{
    private final ControlColorDisplay controlBee;
    private final Point boxPosition;
    
    public ControlColorOption(final ControlList<IFlowerColor> controlList, final IFlowerColor option, final int y) {
        super(controlList, option, option.getColorName(), y);
        this.setSize(new Point(this.getSize().xPos(), 20));
        this.controlBee = new ControlColorDisplay(this, 2, 2, option);
        this.addAttribute(Attribute.MOUSE_OVER);
        CraftGUIUtil.moveWidget(this.textWidget, new Point(22, 0));
        this.textWidget.setSize(this.textWidget.getSize().sub(new Point(24, 0)));
        final int th = CraftGUI.RENDER.textHeight(this.textWidget.getValue(), this.textWidget.getSize().xPos());
        final int height = Math.max(20, th + 6);
        this.setSize(new Point(this.getSize().xPos(), height));
        this.textWidget.setSize(new Point(this.textWidget.getSize().xPos(), height));
        this.boxPosition = new Point(2, (height - 18) / 2);
    }
}
