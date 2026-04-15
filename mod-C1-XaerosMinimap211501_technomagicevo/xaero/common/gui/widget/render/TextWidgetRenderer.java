// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.render;

import xaero.common.gui.widget.ScalableWidget;
import net.minecraft.client.Minecraft;
import xaero.common.gui.widget.TextWidget;

public class TextWidgetRenderer extends ScalableWidgetRenderer<TextWidget>
{
    @Override
    protected void renderScaled(final int width, final int height, final int mouseX, final int mouseY, final double guiScale, final TextWidget widget) {
        Minecraft.func_71410_x().field_71466_p.func_78276_b(widget.getText(), 0, 0, 16777215);
    }
}
