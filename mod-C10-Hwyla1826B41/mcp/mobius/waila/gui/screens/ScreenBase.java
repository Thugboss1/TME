// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.screens;

import java.util.Iterator;
import org.lwjgl.input.Mouse;
import mcp.mobius.waila.gui.widgets.LayoutCanvas;
import mcp.mobius.waila.gui.interfaces.IWidget;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public abstract class ScreenBase extends GuiScreen
{
    protected GuiScreen parent;
    protected Minecraft field_146297_k;
    protected HashMap<String, IWidget> widgets;
    
    public ScreenBase(final GuiScreen parent) {
        this.parent = parent;
        this.field_146297_k = Minecraft.func_71410_x();
        this.widgets = new HashMap<String, IWidget>();
        this.addWidget("canvas", new LayoutCanvas());
        Mouse.getDWheel();
    }
    
    public IWidget addWidget(final String name, final IWidget widget) {
        this.widgets.put(name, widget);
        return this.getWidget(name);
    }
    
    public IWidget getWidget(final String name) {
        return this.widgets.get(name);
    }
    
    public IWidget delWidget(final String name) {
        final IWidget widget = this.getWidget(name);
        this.widgets.remove(widget);
        return widget;
    }
    
    public IWidget getRoot() {
        return this.getWidget("canvas");
    }
    
    public void func_73863_a(final int i, final int j, final float f) {
        this.func_146276_q_();
        super.func_73863_a(i, j, f);
        for (final IWidget widget : this.widgets.values()) {
            widget.draw();
        }
    }
    
    public void display() {
        this.field_146297_k.func_147108_a((GuiScreen)this);
    }
    
    public void func_73869_a(final char keyChar, final int keyID) {
        if (keyID == 1) {
            if (this.parent == null) {
                this.field_146297_k.func_147108_a((GuiScreen)null);
                this.field_146297_k.func_71381_h();
            }
            else {
                this.field_146297_k.func_147108_a(this.parent);
            }
        }
    }
    
    public void func_146274_d() {
        this.getRoot().handleMouseInput();
    }
}
