// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import java.awt.Point;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiScreen;

public class GuiScreenWidget extends GuiScreen implements IGuiActionListener
{
    public ArrayList<GuiWidget> widgets;
    public int xSize;
    public int ySize;
    public int guiTop;
    public int guiLeft;
    
    public GuiScreenWidget() {
        this(176, 166);
    }
    
    public GuiScreenWidget(final int xSize, final int ySize) {
        this.widgets = new ArrayList<GuiWidget>();
        this.xSize = xSize;
        this.ySize = ySize;
    }
    
    public void func_73866_w_() {
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        if (!this.widgets.isEmpty()) {
            this.resize();
        }
    }
    
    public void reset() {
        this.widgets.clear();
        this.func_73866_w_();
        this.addWidgets();
        this.resize();
    }
    
    public void func_146280_a(final Minecraft mc, final int i, final int j) {
        final boolean init = this.field_146297_k == null;
        super.func_146280_a(mc, i, j);
        if (init) {
            this.addWidgets();
            this.resize();
        }
    }
    
    public void add(final GuiWidget widget) {
        this.widgets.add(widget);
        widget.onAdded(this);
    }
    
    public void func_73863_a(final int mousex, final int mousey, final float f) {
        GlStateManager.func_179109_b((float)this.guiLeft, (float)this.guiTop, 0.0f);
        this.drawBackground();
        for (final GuiWidget widget : this.widgets) {
            widget.draw(mousex - this.guiLeft, mousey - this.guiTop, f);
        }
        this.drawForeground();
        GlStateManager.func_179109_b((float)(-this.guiLeft), (float)(-this.guiTop), 0.0f);
    }
    
    public void drawBackground() {
    }
    
    public void drawForeground() {
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        for (final GuiWidget widget : this.widgets) {
            widget.mouseClicked(x - this.guiLeft, y - this.guiTop, button);
        }
    }
    
    protected void func_146286_b(final int x, final int y, final int button) {
        super.func_146286_b(x, y, button);
        for (final GuiWidget widget : this.widgets) {
            widget.mouseReleased(x - this.guiLeft, y - this.guiTop, button);
        }
    }
    
    protected void func_146273_a(final int x, final int y, final int button, final long time) {
        super.func_146273_a(x, y, button, time);
        for (final GuiWidget widget : this.widgets) {
            widget.mouseDragged(x - this.guiLeft, y - this.guiTop, button, time);
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.field_146297_k.field_71462_r == this) {
            for (final GuiWidget widget : this.widgets) {
                widget.update();
            }
        }
    }
    
    public void func_73869_a(final char c, final int keycode) throws IOException {
        super.func_73869_a(c, keycode);
        for (final GuiWidget widget : this.widgets) {
            widget.keyTyped(c, keycode);
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int i = Mouse.getEventDWheel();
        if (i != 0) {
            final Point p = GuiDraw.getMousePosition();
            final int scroll = (i > 0) ? 1 : -1;
            for (final GuiWidget widget : this.widgets) {
                widget.mouseScrolled(p.x, p.y, scroll);
            }
        }
    }
    
    public void actionPerformed(final String ident, final Object... params) {
    }
    
    public void resize() {
    }
    
    public void addWidgets() {
    }
}
