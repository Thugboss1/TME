// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.helpers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import thaumicenergistics.client.gui.GuiBase;

public class GuiScrollBar
{
    private int x;
    private int y;
    private int height;
    private int rows;
    private int minScroll;
    private int maxScroll;
    private int currentPosition;
    
    public GuiScrollBar(final int x, final int y, final int height) {
        this.rows = 6;
        this.minScroll = 0;
        this.maxScroll = 0;
        this.currentPosition = 0;
        this.x = x;
        this.y = y;
        this.height = height;
    }
    
    public void draw(final GuiBase gui) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("minecraft", "textures/gui/container/creative_inventory/tabs.png"));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.getRange() == 0) {
            gui.func_73729_b(this.x, this.y, 244, 0, 12, 15);
        }
        else {
            final int offset = (this.currentPosition - this.minScroll) * (this.height - 15) / this.getRange();
            gui.func_73729_b(this.x, this.y + offset, 232, 0, 12, 15);
        }
    }
    
    public void wheel(float delta) {
        delta = Math.max(Math.min(-delta, 1.0f), -1.0f);
        this.currentPosition += (int)(delta * this.rows);
        this.lockRange();
    }
    
    public void click(final int mouseY) {
        if (this.getRange() == 0) {
            return;
        }
        this.currentPosition = mouseY - this.getY();
        this.currentPosition = this.minScroll + this.currentPosition * 2 * this.getRange() / this.height;
        this.currentPosition = this.currentPosition + 1 >> 1;
        this.lockRange();
    }
    
    private void lockRange() {
        this.currentPosition = Math.max(Math.min(this.currentPosition, this.maxScroll), this.minScroll);
    }
    
    public void setRange(final int min, final int max, final int rows) {
        this.minScroll = min;
        this.maxScroll = max;
        this.rows = rows;
        if (this.minScroll > this.maxScroll) {
            this.maxScroll = this.minScroll;
        }
        this.lockRange();
    }
    
    public int getRange() {
        return this.maxScroll - this.minScroll;
    }
    
    public void setRows(final int rows) {
        this.rows = rows;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public float getCurrentPosition() {
        return (float)this.currentPosition;
    }
    
    public int getRows() {
        return this.rows;
    }
}
