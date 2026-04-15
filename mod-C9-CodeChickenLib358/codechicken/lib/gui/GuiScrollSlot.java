// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import java.awt.Rectangle;

public abstract class GuiScrollSlot extends GuiScrollPane
{
    protected String actionCommand;
    public boolean focused;
    protected ClickCounter<Integer> click;
    public boolean smoothScroll;
    
    public GuiScrollSlot(final int x, final int y, final int width, final int height) {
        super(x, y, width, height);
        this.click = new ClickCounter<Integer>();
        this.smoothScroll = true;
        this.setMargins(3, 2, 3, 2);
    }
    
    public GuiScrollSlot setActionCommand(final String s) {
        this.actionCommand = s;
        return this;
    }
    
    public void setSmoothScroll(final boolean b) {
        this.smoothScroll = b;
    }
    
    public abstract int getSlotHeight(final int p0);
    
    protected abstract int getNumSlots();
    
    public void selectNext() {
    }
    
    public void selectPrev() {
    }
    
    protected abstract void slotClicked(final int p0, final int p1, final int p2, final int p3, final int p4);
    
    protected abstract void drawSlot(final int p0, final int p1, final int p2, final int p3, final int p4, final float p5);
    
    protected void unfocus() {
    }
    
    public void setFocused(final boolean focus) {
        if (!(this.focused = focus)) {
            this.unfocus();
        }
    }
    
    @Override
    public int contentHeight() {
        return this.getSlotY(this.getNumSlots());
    }
    
    public int getSlotY(final int slot) {
        int h = 0;
        for (int i = 0; i < slot; ++i) {
            h += this.getSlotHeight(i);
        }
        return h;
    }
    
    public int getSlot(final int my) {
        if (my < 0) {
            return -1;
        }
        int y = 0;
        for (int i = 0; i < this.getNumSlots(); ++i) {
            final int h = this.getSlotHeight(i);
            if (my >= y && my < y + h) {
                return i;
            }
            y += h;
        }
        return -1;
    }
    
    public int getClickedSlot(final int my) {
        return this.getSlot(my - this.windowBounds().y + this.scrolledPixels());
    }
    
    @Override
    public int scrolledPixels() {
        int scrolled = super.scrolledPixels();
        if (!this.smoothScroll) {
            final int slot = this.getSlot(scrolled);
            final int sloty = this.getSlotY(slot);
            final int sloth = this.getSlotHeight(slot);
            scrolled = sloty + (int)((scrolled - sloty) / (double)sloth + 0.5) * sloth;
        }
        return scrolled;
    }
    
    public int scrollbarAlignment() {
        return 1;
    }
    
    @Override
    public int scrollbarGuideAlignment() {
        return this.scrollbarAlignment();
    }
    
    @Override
    public Rectangle scrollbarBounds() {
        final Rectangle r = super.scrollbarBounds();
        if (this.scrollbarAlignment() == -1) {
            r.x = this.x;
        }
        return r;
    }
    
    public void showSlot(final int slot) {
        this.showSlot(this.getSlotY(slot), this.getSlotHeight(slot));
    }
    
    @Override
    public void slotDown(final int mx, final int my, final int button) {
        final int slot = this.getSlot(my);
        this.click.mouseDown((slot >= 0) ? Integer.valueOf(slot) : null, button);
    }
    
    @Override
    public void slotUp(final int mx, final int my, final int button) {
        final int slot = this.getSlot(my);
        final int c = this.click.mouseUp((slot >= 0) ? Integer.valueOf(slot) : null, button);
        if (c > 0 && slot >= 0) {
            this.slotClicked(slot, button, mx, my - this.getSlotY(slot), c);
        }
    }
    
    @Override
    public void keyTyped(final char c, final int keycode) {
        if (!this.focused) {
            return;
        }
        if (keycode == 200) {
            this.selectPrev();
        }
        if (keycode == 208) {
            this.selectNext();
        }
        if (keycode == 28 && this.actionCommand != null) {
            this.sendAction(this.actionCommand, new Object[0]);
        }
    }
    
    @Override
    public void drawContent(final int mx, final int my, final float frame) {
        final int scrolled = this.scrolledPixels();
        final Rectangle w = this.windowBounds();
        int y = 0;
        for (int slot = 0; slot < this.getNumSlots(); ++slot) {
            final int h = this.getSlotHeight(slot);
            if (y + h > scrolled && y < scrolled + w.height) {
                this.drawSlot(slot, w.x, w.y + y - this.scrolledPixels(), mx, my - y, frame);
            }
            y += h;
        }
    }
}
