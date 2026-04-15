// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import codechicken.lib.vec.Rectangle4i;
import codechicken.lib.math.MathHelper;
import java.awt.Dimension;
import java.awt.Rectangle;

public abstract class GuiScrollPane extends GuiWidget
{
    protected int scrollclicky;
    protected float scrollpercent;
    protected int scrollmousey;
    protected float percentscrolled;
    public int marginleft;
    public int margintop;
    public int marginright;
    public int marginbottom;
    
    public GuiScrollPane(final int x, final int y, final int width, final int height) {
        super(x, y, width, height);
        this.scrollclicky = -1;
    }
    
    public void setMargins(final int left, final int top, final int right, final int bottom) {
        this.marginleft = left;
        this.margintop = top;
        this.marginright = right;
        this.marginbottom = bottom;
    }
    
    public Rectangle windowBounds() {
        return new Rectangle(this.x + this.marginleft, this.y + this.margintop, this.width - this.marginleft - this.marginright, this.height - this.margintop - this.marginbottom);
    }
    
    public abstract int contentHeight();
    
    public Dimension scrollbarDim() {
        final int h = (int)(this.windowBounds().getHeight() / this.contentHeight() * this.height);
        return new Dimension(5, (h > this.height) ? this.height : ((h < this.height / 15) ? (this.height / 15) : h));
    }
    
    public Rectangle scrollbarBounds() {
        final Dimension dim = this.scrollbarDim();
        return new Rectangle(this.x + this.width - dim.width, this.y + (int)((this.height - dim.height) * this.percentscrolled + 0.4999), dim.width, dim.height);
    }
    
    public void scrollUp() {
        this.scroll(-5);
    }
    
    public void scrollDown() {
        this.scroll(5);
    }
    
    public void scroll(final int i) {
        this.percentscrolled += i * this.height / (float)(2 * this.contentHeight());
        this.calculatePercentScrolled();
    }
    
    public void calculatePercentScrolled() {
        final int barempty = this.height - this.scrollbarDim().height;
        if (this.isScrolling()) {
            final int scrolldiff = this.scrollmousey - this.scrollclicky;
            this.percentscrolled = scrolldiff / (float)barempty + this.scrollpercent;
        }
        this.percentscrolled = MathHelper.clip(this.percentscrolled, 0.0f, 1.0f);
    }
    
    public boolean isScrolling() {
        return this.scrollclicky >= 0;
    }
    
    public boolean hasScrollbar() {
        return this.contentHeight() > this.height;
    }
    
    public int scrollbarGuideAlignment() {
        return -1;
    }
    
    public void showSlot(final int sloty, final int slotHeight) {
        final Rectangle w = this.windowBounds();
        if (sloty + slotHeight > w.y + w.height) {
            final int diff = sloty - (w.y + w.height - slotHeight);
            this.percentscrolled += (float)(diff / (double)(this.contentHeight() - w.height));
            this.calculatePercentScrolled();
        }
        else if (sloty < w.y) {
            final int diff = w.y - sloty;
            this.percentscrolled -= (float)(diff / (double)(this.contentHeight() - w.height));
            this.calculatePercentScrolled();
        }
    }
    
    @Override
    public void mouseClicked(final int mx, final int my, final int button) {
        final Rectangle sbar = this.scrollbarBounds();
        final Rectangle w = this.windowBounds();
        final int barempty = this.height - sbar.height;
        if (button == 0 && sbar.height < this.height && mx >= sbar.x && mx <= sbar.x + sbar.width && my >= this.y && my <= this.y + this.height) {
            if (my < sbar.y) {
                this.percentscrolled = (my - this.y) / (float)barempty;
                this.calculatePercentScrolled();
            }
            else if (my > sbar.y + sbar.height) {
                this.percentscrolled = (my - this.y - sbar.height + 1) / (float)barempty;
                this.calculatePercentScrolled();
            }
            else {
                this.scrollclicky = my;
                this.scrollpercent = this.percentscrolled;
                this.scrollmousey = my;
            }
        }
        else if (w.contains(mx, my)) {
            this.slotDown(mx - w.x, my - w.y + this.scrolledPixels(), button);
        }
    }
    
    public void slotDown(final int mx, final int my, final int button) {
    }
    
    public void slotUp(final int mx, final int my, final int button) {
    }
    
    @Override
    public void mouseReleased(final int mx, final int my, final int button) {
        final Rectangle w = this.windowBounds();
        if (this.isScrolling() && button == 0) {
            this.scrollclicky = -1;
        }
        else if (w.contains(mx, my)) {
            this.slotUp(mx - w.x, my - w.y + this.scrolledPixels(), button);
        }
    }
    
    @Override
    public void mouseDragged(final int mousex, final int mousey, final int button, final long time) {
        if (this.isScrolling()) {
            final int scrolldiff = mousey - this.scrollclicky;
            final int sbarh = this.scrollbarDim().height;
            final int barupallowed = (int)((this.height - sbarh) * this.scrollpercent + 0.5);
            final int bardownallowed = this.height - sbarh - barupallowed;
            if (-scrolldiff > barupallowed) {
                this.scrollmousey = this.scrollclicky - barupallowed;
            }
            else if (scrolldiff > bardownallowed) {
                this.scrollmousey = this.scrollclicky + bardownallowed;
            }
            else {
                this.scrollmousey = mousey;
            }
            this.calculatePercentScrolled();
        }
    }
    
    public int scrolledPixels() {
        int scrolled = (int)((this.contentHeight() - this.windowBounds().height) * this.percentscrolled + 0.5);
        if (scrolled < 0) {
            scrolled = 0;
        }
        return scrolled;
    }
    
    public Rectangle4i bounds() {
        return new Rectangle4i(this.x, this.y, this.width, this.height);
    }
    
    public boolean contains(final int mx, final int my) {
        return this.bounds().contains(mx, my);
    }
    
    @Override
    public void draw(final int mx, final int my, final float frame) {
        final Rectangle w = this.windowBounds();
        this.drawBackground(frame);
        this.drawContent(mx - w.x, my + this.scrolledPixels() - w.y, frame);
        this.drawOverlay(frame);
        this.drawScrollbar(frame);
    }
    
    public void drawBackground(final float frame) {
        func_73734_a(this.x, this.y, this.x + this.width, this.y + this.height, -16777216);
    }
    
    public abstract void drawContent(final int p0, final int p1, final float p2);
    
    public void drawOverlay(final float frame) {
        func_73734_a(this.x, this.y - 1, this.x + this.width, this.y, -6250336);
        func_73734_a(this.x, this.y + this.height, this.x + this.width, this.y + this.height + 1, -6250336);
        func_73734_a(this.x - 1, this.y - 1, this.x, this.y + this.height + 1, -6250336);
        func_73734_a(this.x + this.width, this.y - 1, this.x + this.width + 1, this.y + this.height + 1, -6250336);
    }
    
    public void drawScrollbar(final float frame) {
        final Rectangle r = this.scrollbarBounds();
        func_73734_a(r.x, r.y, r.x + r.width, r.y + r.height, -7631989);
        func_73734_a(r.x, r.y, r.x + r.width - 1, r.y + r.height - 1, -986896);
        func_73734_a(r.x + 1, r.y + 1, r.x + r.width, r.y + r.height, -11184811);
        func_73734_a(r.x + 1, r.y + 1, r.x + r.width - 1, r.y + r.height - 1, -3750202);
        final int algn = this.scrollbarGuideAlignment();
        if (algn != 0) {
            func_73734_a((algn > 0) ? (r.x + r.width) : (r.x - 1), this.y, r.x, this.y + this.height, -8355712);
        }
    }
}
