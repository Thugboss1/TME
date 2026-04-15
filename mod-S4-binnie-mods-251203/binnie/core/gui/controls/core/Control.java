// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls.core;

import binnie.core.gui.minecraft.Window;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Point;
import java.util.ArrayList;
import binnie.core.api.gui.IWidget;
import java.util.List;
import binnie.core.gui.ITooltip;
import binnie.core.gui.ITooltipHelp;
import binnie.core.gui.Widget;

public class Control extends Widget implements ITooltipHelp, ITooltip
{
    private final List<String> helpStrings;
    private final List<String> tooltipStrings;
    
    public Control(final IWidget parent, final int xPos, final int yPos, final int width, final int height) {
        super(parent);
        this.helpStrings = new ArrayList<String>();
        this.tooltipStrings = new ArrayList<String>();
        this.position = new Point(xPos, yPos);
        this.size = new Point(width, height);
    }
    
    public Control(final IWidget parent, final IArea area) {
        this(parent, area.xPos(), area.yPos(), area.width(), area.height());
    }
    
    public void addHelp(final String string) {
        this.helpStrings.add(string);
    }
    
    public void addHelp(final String[] strings) {
        for (final String string : strings) {
            this.addHelp(string);
        }
    }
    
    public void addTooltip(final String string) {
        this.addAttribute(Attribute.MOUSE_OVER);
        this.tooltipStrings.add(string);
    }
    
    public void addTooltip(final String[] strings) {
        for (final String string : strings) {
            this.addTooltip(string);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getHelpTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.helpStrings);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.tooltipStrings);
    }
    
    public Window getWindow() {
        return (Window)this.getTopParent();
    }
}
