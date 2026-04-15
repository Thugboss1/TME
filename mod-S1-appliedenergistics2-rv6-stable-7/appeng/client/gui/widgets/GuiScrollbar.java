// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import net.minecraft.client.renderer.GlStateManager;
import appeng.client.gui.AEBaseGui;

public class GuiScrollbar implements IScrollSource
{
    private int displayX;
    private int displayY;
    private int width;
    private int height;
    private int pageSize;
    private int maxScroll;
    private int minScroll;
    private int currentScroll;
    
    public GuiScrollbar() {
        this.displayX = 0;
        this.displayY = 0;
        this.width = 12;
        this.height = 16;
        this.pageSize = 1;
        this.maxScroll = 0;
        this.minScroll = 0;
        this.currentScroll = 0;
    }
    
    public void draw(final AEBaseGui g) {
        g.bindTexture("minecraft", "gui/container/creative_inventory/tabs.png");
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.getRange() == 0) {
            g.func_73729_b(this.displayX, this.displayY, 232 + this.width, 0, this.width, 15);
        }
        else {
            final int offset = (this.currentScroll - this.minScroll) * (this.height - 15) / this.getRange();
            g.func_73729_b(this.displayX, offset + this.displayY, 232, 0, this.width, 15);
        }
    }
    
    private int getRange() {
        return this.maxScroll - this.minScroll;
    }
    
    public int getLeft() {
        return this.displayX;
    }
    
    public GuiScrollbar setLeft(final int v) {
        this.displayX = v;
        return this;
    }
    
    public int getTop() {
        return this.displayY;
    }
    
    public GuiScrollbar setTop(final int v) {
        this.displayY = v;
        return this;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public GuiScrollbar setWidth(final int v) {
        this.width = v;
        return this;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public GuiScrollbar setHeight(final int v) {
        this.height = v;
        return this;
    }
    
    public void setRange(final int min, final int max, final int pageSize) {
        this.minScroll = min;
        this.maxScroll = max;
        this.pageSize = pageSize;
        if (this.minScroll > this.maxScroll) {
            this.maxScroll = this.minScroll;
        }
        this.applyRange();
    }
    
    private void applyRange() {
        this.currentScroll = Math.max(Math.min(this.currentScroll, this.maxScroll), this.minScroll);
    }
    
    @Override
    public int getCurrentScroll() {
        return this.currentScroll;
    }
    
    public void click(final AEBaseGui aeBaseGui, final int x, final int y) {
        if (this.getRange() == 0) {
            return;
        }
        if (x > this.displayX && x <= this.displayX + this.width && y > this.displayY && y <= this.displayY + this.height) {
            this.currentScroll = y - this.displayY;
            this.currentScroll = this.minScroll + this.currentScroll * 2 * this.getRange() / this.height;
            this.currentScroll = this.currentScroll + 1 >> 1;
            this.applyRange();
        }
    }
    
    public void wheel(int delta) {
        delta = Math.max(Math.min(-delta, 1), -1);
        this.currentScroll += delta * this.pageSize;
        this.applyRange();
    }
}
