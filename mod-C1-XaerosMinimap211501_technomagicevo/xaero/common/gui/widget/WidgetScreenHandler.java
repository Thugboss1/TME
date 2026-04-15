// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiScreen;
import xaero.common.gui.widget.render.WidgetRenderer;
import xaero.common.gui.widget.init.WidgetInitializer;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class WidgetScreenHandler
{
    private List<Widget> widgets;
    
    public WidgetScreenHandler() {
        this.widgets = new ArrayList<Widget>();
    }
    
    void addWidget(final Widget widget) {
        if (widget != null) {
            this.widgets.add(widget);
        }
    }
    
    public void initialize(final WidgetScreen screen, final int width, final int height) {
        for (final Widget w : this.widgets) {
            if (w.getLocation().isAssignableFrom(screen.getClass())) {
                final WidgetInitializer widgetInit = w.getType().widgetInit;
                if (widgetInit == null) {
                    continue;
                }
                widgetInit.init(screen, width, height, w);
            }
        }
    }
    
    public void render(final WidgetScreen screen, final int width, final int height, final int mouseX, final int mouseY, final double guiScale) {
        for (final Widget w : this.widgets) {
            if (w.getLocation().isAssignableFrom(screen.getClass())) {
                final WidgetRenderer renderer = w.getType().widgetRenderer;
                if (renderer == null) {
                    continue;
                }
                renderer.render(width, height, mouseX, mouseY, guiScale, w);
            }
        }
    }
    
    public void renderTooltips(final GuiScreen screen, final int width, final int height, final int mouseX, final int mouseY, final double guiScale) {
        for (final Widget w : this.widgets) {
            if (w.getLocation().isAssignableFrom(screen.getClass())) {
                this.renderTooltip(width, height, mouseX, mouseY, guiScale, w);
            }
        }
    }
    
    private void renderTooltip(final int width, final int height, final int mouseX, final int mouseY, final double guiScale, final Widget widget) {
        if (widget.getOnHover() != HoverAction.TOOLTIP || widget.getTooltip() == null) {
            return;
        }
        final int x = widget.getBoxX(width, guiScale);
        final int y = widget.getBoxY(height, guiScale);
        final int w = widget.getBoxW(guiScale);
        final int h = widget.getBoxH(guiScale);
        if (mouseX >= x && mouseY >= y && mouseX < x + w && mouseY < y + h) {
            widget.getCursorBox().drawBox(mouseX, mouseY, width, height);
        }
    }
    
    public void handleClick(final GuiScreen screen, final int width, final int height, final int mouseX, final int mouseY, final double guiScale) {
        for (final Widget w : this.widgets) {
            if (w.getLocation().isAssignableFrom(screen.getClass())) {
                this.handleWidgetClick(screen, width, height, mouseX, mouseY, guiScale, w);
            }
        }
    }
    
    private void handleWidgetClick(final GuiScreen screen, final int width, final int height, final int mouseX, final int mouseY, final double guiScale, final Widget widget) {
        if (widget.getOnClick() == ClickAction.NOTHING || widget.getType() == WidgetType.BUTTON) {
            return;
        }
        final int x = widget.getBoxX(width, guiScale);
        final int y = widget.getBoxY(height, guiScale);
        final int w = widget.getBoxW(guiScale);
        final int h = widget.getBoxH(guiScale);
        if (mouseX >= x && mouseY >= y && mouseX < x + w && mouseY < y + h) {
            final WidgetClickHandler clickHandler = widget.getOnClick().clickHandler;
            if (clickHandler != null) {
                clickHandler.onClick(screen, widget);
            }
        }
    }
    
    public void handleButton(final WidgetScreen screen, final GuiWidgetButton button) {
        button.onClick(screen);
    }
}
