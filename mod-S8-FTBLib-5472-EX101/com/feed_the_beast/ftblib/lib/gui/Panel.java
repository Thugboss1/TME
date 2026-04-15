// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import javax.annotation.Nullable;
import net.minecraft.util.math.MathHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.awt.Color;
import java.util.Iterator;
import com.feed_the_beast.ftblib.FTBLib;
import java.util.ArrayList;
import java.util.List;

public abstract class Panel extends Widget
{
    public final List<Widget> widgets;
    private double scrollX;
    private double scrollY;
    private int offsetX;
    private int offsetY;
    private boolean unicode;
    private boolean onlyRenderWidgetsInside;
    private boolean onlyInteractWithWidgetsInside;
    private int scrollStep;
    private int contentWidth;
    private int contentHeight;
    public int contentWidthExtra;
    public int contentHeightExtra;
    public PanelScrollBar attachedScrollbar;
    
    public Panel(final Panel panel) {
        super(panel);
        this.scrollX = 0.0;
        this.scrollY = 0.0;
        this.offsetX = 0;
        this.offsetY = 0;
        this.unicode = false;
        this.onlyRenderWidgetsInside = true;
        this.onlyInteractWithWidgetsInside = true;
        this.scrollStep = 20;
        this.contentWidth = -1;
        this.contentHeight = -1;
        this.attachedScrollbar = null;
        this.widgets = new ArrayList<Widget>();
    }
    
    public boolean getUnicode() {
        return this.unicode;
    }
    
    public void setUnicode(final boolean value) {
        this.unicode = value;
    }
    
    public boolean getOnlyRenderWidgetsInside() {
        return this.onlyRenderWidgetsInside;
    }
    
    public void setOnlyRenderWidgetsInside(final boolean value) {
        this.onlyRenderWidgetsInside = value;
    }
    
    public boolean getOnlyInteractWithWidgetsInside() {
        return this.onlyInteractWithWidgetsInside;
    }
    
    public void setOnlyInteractWithWidgetsInside(final boolean value) {
        this.onlyInteractWithWidgetsInside = value;
    }
    
    public abstract void addWidgets();
    
    public abstract void alignWidgets();
    
    public void clearWidgets() {
        this.widgets.clear();
    }
    
    public void refreshWidgets() {
        final int n = -1;
        this.contentHeight = n;
        this.contentWidth = n;
        this.clearWidgets();
        final Theme theme = this.getGui().getTheme();
        theme.pushFontUnicode(this.getUnicode());
        try {
            this.addWidgets();
        }
        catch (final MismatchingParentPanelException ex) {
            FTBLib.LOGGER.error(ex.getMessage());
        }
        catch (final Exception ex2) {
            ex2.printStackTrace();
        }
        for (final Widget widget : this.widgets) {
            if (widget instanceof Panel) {
                ((Panel)widget).refreshWidgets();
            }
        }
        this.alignWidgets();
        theme.popFontUnicode();
    }
    
    public void add(final Widget widget) {
        if (widget.parent != this) {
            throw new MismatchingParentPanelException(this, widget);
        }
        this.widgets.add(widget);
        final int n = -1;
        this.contentHeight = n;
        this.contentWidth = n;
    }
    
    public void addAll(final Iterable<? extends Widget> list) {
        for (final Widget w : list) {
            this.add(w);
        }
    }
    
    public final int align(final WidgetLayout layout) {
        return layout.align(this);
    }
    
    @Override
    public int getX() {
        return super.getX() + this.offsetX;
    }
    
    @Override
    public int getY() {
        return super.getY() + this.offsetY;
    }
    
    public int getContentWidth() {
        if (this.contentWidth == -1) {
            int minX = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            for (final Widget widget : this.widgets) {
                if (widget.posX < minX) {
                    minX = widget.posX;
                }
                if (widget.posX + widget.width > maxX) {
                    maxX = widget.posX + widget.width;
                }
            }
            this.contentWidth = maxX - minX + this.contentWidthExtra;
        }
        return this.contentWidth;
    }
    
    public int getContentHeight() {
        if (this.contentHeight == -1) {
            int minY = Integer.MAX_VALUE;
            int maxY = Integer.MIN_VALUE;
            for (final Widget widget : this.widgets) {
                if (widget.posY < minY) {
                    minY = widget.posY;
                }
                if (widget.posY + widget.height > maxY) {
                    maxY = widget.posY + widget.height;
                }
            }
            this.contentHeight = maxY - minY + this.contentHeightExtra;
        }
        return this.contentHeight;
    }
    
    public void setOffset(final boolean flag) {
        if (flag) {
            this.offsetX = (int)(-this.scrollX);
            this.offsetY = (int)(-this.scrollY);
        }
        else {
            final int n = 0;
            this.offsetY = n;
            this.offsetX = n;
        }
    }
    
    public boolean isOffset() {
        return this.offsetX != 0 || this.offsetY != 0;
    }
    
    public void setScrollX(final double scroll) {
        this.scrollX = scroll;
    }
    
    public void setScrollY(final double scroll) {
        this.scrollY = scroll;
    }
    
    public double getScrollX() {
        return this.scrollX;
    }
    
    public double getScrollY() {
        return this.scrollY;
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        final boolean renderInside = this.getOnlyRenderWidgetsInside();
        theme.pushFontUnicode(this.getUnicode());
        this.drawBackground(theme, x, y, w, h);
        if (renderInside) {
            GuiHelper.pushScissor(this.getScreen(), x, y, w, h);
        }
        this.setOffset(true);
        this.drawOffsetBackground(theme, x + this.offsetX, y + this.offsetY, w, h);
        for (int i = 0; i < this.widgets.size(); ++i) {
            final Widget widget = this.widgets.get(i);
            if (widget.shouldDraw() && (!renderInside || widget.collidesWith(x, y, w, h))) {
                this.drawWidget(theme, widget, i, x + this.offsetX, y + this.offsetY, w, h);
            }
        }
        this.setOffset(false);
        if (renderInside) {
            GuiHelper.popScissor(this.getScreen());
        }
        theme.popFontUnicode();
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    public void drawOffsetBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    public void drawWidget(final Theme theme, final Widget widget, final int index, final int x, final int y, final int w, final int h) {
        final int wx = widget.getX();
        final int wy = widget.getY();
        final int ww = widget.width;
        final int wh = widget.height;
        widget.draw(theme, wx, wy, ww, wh);
        if (Theme.renderDebugBoxes) {
            final Color4I col = Color4I.rgb(Color.HSBtoRGB((widget.hashCode() & 0xFF) / 255.0f, 1.0f, 1.0f));
            GuiHelper.drawHollowRect(wx, wy, ww, wh, col.withAlpha(150), false);
            col.withAlpha(30).draw(wx + 1, wy + 1, ww - 2, wh - 2);
        }
    }
    
    @Override
    public void addMouseOverText(final List<String> list) {
        if (!this.shouldAddMouseOverText() || (this.getOnlyInteractWithWidgetsInside() && !this.isMouseOver())) {
            return;
        }
        final Theme theme = this.getGui().getTheme();
        theme.pushFontUnicode(this.getUnicode());
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.shouldAddMouseOverText()) {
                widget.addMouseOverText(list);
                if (Theme.renderDebugBoxes) {
                    list.add(TextFormatting.DARK_GRAY + widget.toString() + "#" + (i + 1) + ": " + widget.width + "x" + widget.height);
                }
            }
        }
        this.setOffset(false);
        theme.popFontUnicode();
    }
    
    @Override
    public void updateMouseOver(final int mouseX, final int mouseY) {
        super.updateMouseOver(mouseX, mouseY);
        this.setOffset(true);
        for (final Widget widget : this.widgets) {
            widget.updateMouseOver(mouseX, mouseY);
        }
        this.setOffset(false);
    }
    
    @Override
    public boolean mousePressed(final MouseButton button) {
        if (this.getOnlyInteractWithWidgetsInside() && !this.isMouseOver()) {
            return false;
        }
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled() && widget.mousePressed(button)) {
                this.setOffset(false);
                return true;
            }
        }
        this.setOffset(false);
        return false;
    }
    
    @Override
    public void mouseReleased(final MouseButton button) {
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled()) {
                widget.mouseReleased(button);
            }
        }
        this.setOffset(false);
    }
    
    @Override
    public boolean mouseScrolled(final int scroll) {
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled() && widget.mouseScrolled(scroll)) {
                this.setOffset(false);
                return true;
            }
        }
        final boolean scrollPanel = this.scrollPanel(scroll);
        this.setOffset(false);
        return scrollPanel;
    }
    
    public boolean scrollPanel(final int scroll) {
        if (this.attachedScrollbar != null || !this.isMouseOver()) {
            return false;
        }
        if (this.isDefaultScrollVertical() != isShiftKeyDown()) {
            return this.movePanelScroll(0.0, -this.getScrollStep() * scroll);
        }
        return this.movePanelScroll(-this.getScrollStep() * scroll, 0.0);
    }
    
    public boolean movePanelScroll(final double dx, final double dy) {
        if (dx == 0.0 && dy == 0.0) {
            return false;
        }
        final double sx = this.getScrollX();
        final double sy = this.getScrollY();
        if (dx != 0.0) {
            final int w = this.getContentWidth();
            if (w > this.width) {
                this.setScrollX(MathHelper.func_151237_a(sx + dx, 0.0, (double)(w - this.width)));
            }
        }
        if (dy != 0.0) {
            final int h = this.getContentHeight();
            if (h > this.height) {
                this.setScrollY(MathHelper.func_151237_a(sy + dy, 0.0, (double)(h - this.height)));
            }
        }
        return this.getScrollX() != sx || this.getScrollY() != sy;
    }
    
    public boolean isDefaultScrollVertical() {
        return true;
    }
    
    public void setScrollStep(final int s) {
        this.scrollStep = s;
    }
    
    public int getScrollStep() {
        return this.scrollStep;
    }
    
    @Override
    public boolean keyPressed(final int key, final char keyChar) {
        if (super.keyPressed(key, keyChar)) {
            return true;
        }
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled() && widget.keyPressed(key, keyChar)) {
                this.setOffset(false);
                return true;
            }
        }
        this.setOffset(false);
        return false;
    }
    
    @Override
    public void keyReleased(final int key) {
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled()) {
                widget.keyReleased(key);
            }
        }
        this.setOffset(false);
    }
    
    @Override
    public void onClosed() {
        for (final Widget widget : this.widgets) {
            widget.onClosed();
        }
    }
    
    @Nullable
    public Widget getWidget(final int index) {
        return (index < 0 || index >= this.widgets.size()) ? null : this.widgets.get(index);
    }
    
    @Nullable
    @Override
    public Object getIngredientUnderMouse() {
        this.setOffset(true);
        for (int i = this.widgets.size() - 1; i >= 0; --i) {
            final Widget widget = this.widgets.get(i);
            if (widget.isEnabled() && widget.isMouseOver()) {
                final Object object = widget.getIngredientUnderMouse();
                if (object != null) {
                    this.setOffset(false);
                    return object;
                }
            }
        }
        this.setOffset(false);
        return null;
    }
    
    @Override
    public void tick() {
        this.setOffset(true);
        for (final Widget widget : this.widgets) {
            if (widget.isEnabled()) {
                widget.tick();
            }
        }
        this.setOffset(false);
    }
    
    public boolean isMouseOverAnyWidget() {
        for (final Widget widget : this.widgets) {
            if (widget.isMouseOver()) {
                return true;
            }
        }
        return false;
    }
}
