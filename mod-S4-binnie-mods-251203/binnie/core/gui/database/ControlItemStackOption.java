// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.gui.CraftGUI;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import binnie.core.gui.controls.listbox.ControlTextOption;

@SideOnly(Side.CLIENT)
public class ControlItemStackOption extends ControlTextOption<ItemStack>
{
    private final ControlItemDisplay controlBee;
    
    public ControlItemStackOption(final ControlList<ItemStack> controlList, final ItemStack option, final int y) {
        super(controlList, option, option.func_82833_r(), y);
        this.setSize(new Point(this.getSize().xPos(), 20));
        (this.controlBee = new ControlItemDisplay(this, 2, 2)).setItemStack(option);
        this.addAttribute(Attribute.MOUSE_OVER);
        CraftGUIUtil.moveWidget(this.textWidget, new Point(22, 0));
        this.textWidget.setSize(this.textWidget.getSize().sub(new Point(24, 0)));
        final int th = CraftGUI.RENDER.textHeight(this.textWidget.getValue(), this.textWidget.getSize().xPos());
        final int height = Math.max(20, th + 6);
        this.setSize(new Point(this.getSize().xPos(), height));
        this.textWidget.setSize(new Point(this.textWidget.getSize().xPos(), height));
        this.controlBee.setPosition(new Point(this.controlBee.getPosition().xPos(), (height - 18) / 2));
    }
}
