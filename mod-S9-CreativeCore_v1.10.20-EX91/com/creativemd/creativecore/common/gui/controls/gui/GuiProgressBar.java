// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import java.util.List;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.utils.tooltip.TooltipUtils;
import java.util.ArrayList;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiProgressBar extends GuiControl
{
    public boolean showToolTip;
    public double pos;
    public double max;
    
    public GuiProgressBar(final String name, final int x, final int y, final int width, final int height, final double max, final double pos) {
        super(name, x, y, width, height);
        this.showToolTip = true;
        this.max = max;
        this.pos = pos;
        this.marginWidth = 0;
    }
    
    public double getPercent() {
        return this.pos / this.max;
    }
    
    @Override
    public boolean hasMouseOverEffect() {
        return false;
    }
    
    @Override
    public ArrayList<String> getTooltip() {
        if (this.showToolTip) {
            final ArrayList<String> toolTip = new ArrayList<String>();
            toolTip.add(TooltipUtils.printNumber((int)Math.round(this.pos)) + "/" + TooltipUtils.printNumber((int)Math.round(this.max)) + " (" + Math.round(this.getPercent() * 100.0) + "%)");
            return toolTip;
        }
        return null;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        final double percent = this.getPercent();
        final int progressWidth = (int)(width * percent);
        if (progressWidth > 1) {
            style.getFace(this).renderStyle(helper, progressWidth, height);
        }
    }
}
