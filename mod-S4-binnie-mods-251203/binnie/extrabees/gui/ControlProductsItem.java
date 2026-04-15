// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.gui;

import binnie.core.gui.controls.ControlText;
import binnie.core.util.I18N;
import java.text.DecimalFormat;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import binnie.core.gui.controls.listbox.ControlOption;

public class ControlProductsItem extends ControlOption<ControlProductsBox.Product>
{
    private final ControlItemDisplay item;
    
    public ControlProductsItem(final ControlList<ControlProductsBox.Product> controlList, final ControlProductsBox.Product value, final int y) {
        super(controlList, value, y);
        (this.item = new ControlItemDisplay(this, 4, 4)).setTooltip();
        final ControlText textWidget = new ControlTextCentered(this, 2, "");
        CraftGUIUtil.moveWidget(textWidget, new Point(12, 0));
        this.item.setItemStack(value.getItem());
        final int time = (int)(55000.0 / value.getChance());
        final int seconds = time / 20;
        final int minutes = seconds / 60;
        final int hours = minutes / 60;
        final DecimalFormat df = new DecimalFormat("#.0");
        if (hours > 1) {
            textWidget.setValue(I18N.localise("genetics.gui.database.control.extrabees.time.hours", df.format(hours)));
        }
        else if (minutes > 1) {
            textWidget.setValue(I18N.localise("genetics.gui.database.control.extrabees.time.min", df.format(minutes)));
        }
        else {
            textWidget.setValue(I18N.localise("genetics.gui.database.control.extrabees.time.sec", df.format(seconds)));
        }
    }
}
