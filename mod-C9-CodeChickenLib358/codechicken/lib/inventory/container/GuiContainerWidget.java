// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import java.awt.Point;
import codechicken.lib.gui.GuiDraw;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import codechicken.lib.gui.GuiWidget;
import java.util.ArrayList;
import codechicken.lib.gui.IGuiActionListener;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiContainerWidget extends GuiContainer implements IGuiActionListener
{
    public ArrayList<GuiWidget> widgets;
    
    public GuiContainerWidget(final Container inventorySlots) {
        this(inventorySlots, 176, 166);
    }
    
    public GuiContainerWidget(final Container inventorySlots, final int xSize, final int ySize) {
        super(inventorySlots);
        this.widgets = new ArrayList<GuiWidget>();
        this.field_146999_f = xSize;
        this.field_147000_g = ySize;
    }
    
    public void func_146280_a(final Minecraft mc, final int i, final int j) {
        super.func_146280_a(mc, i, j);
        if (this.widgets.isEmpty()) {
            this.addWidgets();
        }
    }
    
    public void add(final GuiWidget widget) {
        this.widgets.add(widget);
        widget.onAdded((GuiScreen)this);
    }
    
    protected void func_146976_a(final float f, final int mousex, final int mousey) {
        GlStateManager.func_179109_b((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        this.drawBackground();
        for (final GuiWidget widget : this.widgets) {
            widget.draw(mousex - this.field_147003_i, mousey - this.field_147009_r, f);
        }
        GlStateManager.func_179109_b((float)(-this.field_147003_i), (float)(-this.field_147009_r), 0.0f);
    }
    
    public void drawBackground() {
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        for (final GuiWidget widget : this.widgets) {
            widget.mouseClicked(x - this.field_147003_i, y - this.field_147009_r, button);
        }
    }
    
    protected void func_146286_b(final int x, final int y, final int button) {
        super.func_146286_b(x, y, button);
        for (final GuiWidget widget : this.widgets) {
            widget.mouseReleased(x - this.field_147003_i, y - this.field_147009_r, button);
        }
    }
    
    protected void func_146273_a(final int x, final int y, final int button, final long time) {
        super.func_146273_a(x, y, button, time);
        for (final GuiWidget widget : this.widgets) {
            widget.mouseDragged(x - this.field_147003_i, y - this.field_147009_r, button, time);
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
    
    public void addWidgets() {
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        this.widgets.clear();
    }
}
