// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import org.lwjgl.util.ReadableColor;
import org.lwjgl.util.Color;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;

public class GuiColoredSteppedSlider extends GuiSteppedSlider
{
    public GuiColorPicker picker;
    public ColorUtils.ColorPart part;
    
    public GuiColoredSteppedSlider(final String name, final int x, final int y, final int width, final int height, final GuiColorPicker picker, final ColorUtils.ColorPart part) {
        super(name, x, y, width, height, part.getColor(picker.color), 0, 255);
        this.picker = picker;
        this.part = part;
    }
    
    @Override
    public void setValue(final double value) {
        super.setValue((int)value);
        if (this.part != null) {
            this.part.setColor(this.picker.color, (int)this.value);
            this.picker.onColorChanged();
        }
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        if (this.part == ColorUtils.ColorPart.ALPHA) {
            final Color startColor = new Color((ReadableColor)this.picker.color);
            startColor.setAlpha(0);
            final Color endColor = new Color((ReadableColor)this.picker.color);
            endColor.setAlpha(255);
            helper.drawHorizontalGradientRect(0, 0, width, height, ColorUtils.RGBAToInt(startColor), ColorUtils.RGBAToInt(endColor));
        }
        else {
            helper.drawHorizontalChannelMaskGradientRect(0, 0, width, height, ColorUtils.RGBAToInt(this.picker.color), this.part.getBrightest());
        }
        super.renderContent(helper, style, width, height);
    }
}
