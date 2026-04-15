// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.init;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import xaero.common.gui.widget.GuiWidgetButton;
import xaero.common.gui.widget.ButtonWidget;
import xaero.common.gui.widget.Widget;
import xaero.common.gui.widget.WidgetScreen;

public class ButtonWidgetInitializer implements WidgetInitializer
{
    @Override
    public void init(final WidgetScreen screen, final int width, final int height, final Widget widget) {
        final ButtonWidget buttonWidget = (ButtonWidget)widget;
        screen.addButtonVisible(new GuiWidgetButton(-1, widget.getX(width), widget.getY(height), buttonWidget.getW(), buttonWidget.getH(), buttonWidget.getButtonText()) {
            @Override
            public void onClick(final WidgetScreen screen) {
                widget.getOnClick().clickHandler.onClick(ButtonWidgetInitializer.this.toScreen(screen), widget);
            }
        });
    }
    
    private GuiScreen toScreen(final WidgetScreen screen) {
        final GuiScreen result = screen.getScreen();
        if (result == screen) {
            return result;
        }
        throw new RuntimeException("Incorrect usage of " + this.getClass());
    }
}
