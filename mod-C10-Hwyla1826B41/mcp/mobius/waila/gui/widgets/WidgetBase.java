// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.gui.events.MouseEvent;
import org.lwjgl.opengl.GL11;
import mcp.mobius.waila.gui.interfaces.Signal;
import org.lwjgl.util.Point;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.Collection;
import mcp.mobius.waila.gui.helpers.ReverseIterator;
import mcp.mobius.waila.gui.interfaces.RenderPriority;
import mcp.mobius.waila.gui.interfaces.CType;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import java.util.LinkedHashMap;
import mcp.mobius.waila.gui.interfaces.IWidget;

public abstract class WidgetBase implements IWidget
{
    protected IWidget parent;
    protected WidgetGeometry geom;
    protected LinkedHashMap<String, IWidget> widgets;
    protected LinkedHashMap<String, IWidget> renderQueue_HIGH;
    protected LinkedHashMap<String, IWidget> renderQueue_MEDIUM;
    protected LinkedHashMap<String, IWidget> renderQueue_LOW;
    protected Minecraft mc;
    protected TextureManager texManager;
    protected ScaledResolution rez;
    protected boolean hasBlending;
    protected boolean hasLight;
    protected int boundTexIndex;
    protected boolean isRendering;
    protected float alpha;
    
    public WidgetBase() {
        this.widgets = new LinkedHashMap<String, IWidget>();
        this.renderQueue_HIGH = new LinkedHashMap<String, IWidget>();
        this.renderQueue_MEDIUM = new LinkedHashMap<String, IWidget>();
        this.renderQueue_LOW = new LinkedHashMap<String, IWidget>();
        this.isRendering = true;
        this.alpha = 1.0f;
        this.setParent(null);
        this.mc = Minecraft.func_71410_x();
        this.rez = new ScaledResolution(this.mc);
        this.texManager = this.mc.field_71446_o;
        this.setGeometry(new WidgetGeometry(0.0, 0.0, 50.0, 50.0, CType.ABSXY, CType.ABSXY));
    }
    
    public WidgetBase(final IWidget parent) {
        this.widgets = new LinkedHashMap<String, IWidget>();
        this.renderQueue_HIGH = new LinkedHashMap<String, IWidget>();
        this.renderQueue_MEDIUM = new LinkedHashMap<String, IWidget>();
        this.renderQueue_LOW = new LinkedHashMap<String, IWidget>();
        this.isRendering = true;
        this.alpha = 1.0f;
        this.setParent(parent);
        this.mc = Minecraft.func_71410_x();
        this.rez = new ScaledResolution(this.mc);
        this.texManager = this.mc.field_71446_o;
        this.setGeometry(new WidgetGeometry(0.0, 0.0, 50.0, 50.0, CType.ABSXY, CType.ABSXY));
    }
    
    @Override
    public IWidget addWidget(final String name, final IWidget widget) {
        return this.addWidget(name, widget, RenderPriority.MEDIUM);
    }
    
    @Override
    public IWidget addWidget(final String name, final IWidget widget, final RenderPriority priority) {
        widget.setParent(this);
        this.widgets.put(name, widget);
        switch (priority) {
            case LOW: {
                this.renderQueue_LOW.put(name, widget);
                break;
            }
            case HIGH: {
                this.renderQueue_HIGH.put(name, widget);
                break;
            }
            case MEDIUM: {
                this.renderQueue_MEDIUM.put(name, widget);
                break;
            }
        }
        return this.getWidget(name);
    }
    
    @Override
    public IWidget getWidget(final String name) {
        return this.widgets.get(name);
    }
    
    @Override
    public IWidget delWidget(final String name) {
        final IWidget widget = this.getWidget(name);
        this.widgets.remove(widget);
        return widget;
    }
    
    @Override
    public IWidget getWidgetAtCoordinates(final double posX, final double posY) {
        for (final IWidget widget : new ReverseIterator(this.widgets.values())) {
            if (posX >= widget.getPos().getX() && posX <= widget.getPos().getX() + widget.getSize().getX() && posY >= widget.getPos().getY() && posY <= widget.getPos().getY() + widget.getSize().getY()) {
                return widget.getWidgetAtCoordinates(posX, posY);
            }
        }
        if (posX >= this.getPos().getX() && posX <= this.getPos().getX() + this.getSize().getX() && posY >= this.getPos().getY() && posY <= this.getPos().getY() + this.getSize().getY()) {
            return this;
        }
        return null;
    }
    
    @Override
    public boolean isWidgetAtCoordinates(final double posx, final double posy) {
        return this.getLeft() <= posx && this.getRight() >= posx && this.getTop() <= posy && this.getBottom() >= posy;
    }
    
    @Override
    public IWidget getParent() {
        return this.parent;
    }
    
    @Override
    public void setParent(final IWidget parent) {
        this.parent = parent;
    }
    
    @Override
    public void draw() {
        this.saveGLState();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
        this.draw(this.getPos());
        for (final IWidget widget : this.renderQueue_LOW.values()) {
            if (widget.shouldRender()) {
                widget.draw();
            }
        }
        for (final IWidget widget : this.renderQueue_MEDIUM.values()) {
            if (widget.shouldRender()) {
                widget.draw();
            }
        }
        for (final IWidget widget : this.renderQueue_HIGH.values()) {
            if (widget.shouldRender()) {
                widget.draw();
            }
        }
        this.loadGLState();
    }
    
    @Override
    public abstract void draw(final Point p0);
    
    @Override
    public IWidget setGeometry(final WidgetGeometry geom) {
        this.geom = geom;
        this.emit(Signal.GEOM_CHANGED, this.geom);
        return this;
    }
    
    public IWidget setGeometry(final double x, final double y, final double sx, final double sy, final CType fp, final CType fs) {
        this.setGeometry(new WidgetGeometry(x, y, sx, sy, fp, fs));
        this.emit(Signal.GEOM_CHANGED, this.geom);
        return this;
    }
    
    @Override
    public WidgetGeometry getGeometry() {
        return this.geom;
    }
    
    @Override
    public Point getPos() {
        return this.geom.getPos(this.parent);
    }
    
    @Override
    public Point getSize() {
        return this.geom.getSize(this.parent);
    }
    
    @Override
    public int getLeft() {
        return this.getPos().getX();
    }
    
    @Override
    public int getRight() {
        return this.getPos().getX() + this.getSize().getX();
    }
    
    @Override
    public int getTop() {
        return this.getPos().getY();
    }
    
    @Override
    public int getBottom() {
        return this.getPos().getY() + this.getSize().getY();
    }
    
    @Override
    public IWidget setPos(final double x, final double y) {
        return this.setPos(x, y, this.geom.fracPosX, this.geom.fracPosY);
    }
    
    @Override
    public IWidget setPos(final double x, final double y, final boolean fracX, final boolean fracY) {
        this.geom.setPos(x, y, fracX, fracY);
        this.emit(Signal.GEOM_CHANGED, this.geom);
        return this;
    }
    
    @Override
    public IWidget setSize(final double sx, final double sy) {
        return this.setSize(sx, sy, this.geom.fracSizeX, this.geom.fracSizeY);
    }
    
    @Override
    public IWidget setSize(final double sx, final double sy, final boolean fracX, final boolean fracY) {
        this.geom.setSize(sx, sy, fracX, fracY);
        this.emit(Signal.GEOM_CHANGED, this.geom);
        return this;
    }
    
    @Override
    public IWidget adjustSize() {
        int minleft = 9999;
        int maxright = 0;
        int mintop = 9999;
        int maxbottom = 0;
        for (final IWidget widget : this.widgets.values()) {
            minleft = Math.min(minleft, widget.getLeft());
            maxright = Math.max(maxright, widget.getRight());
            mintop = Math.min(mintop, widget.getTop());
            maxbottom = Math.max(maxbottom, widget.getBottom());
        }
        this.setSize(maxright - minleft, maxbottom - mintop, false, false);
        this.emit(Signal.GEOM_CHANGED, this.geom);
        return this;
    }
    
    protected void saveGLState() {
        this.hasBlending = GL11.glGetBoolean(3042);
        this.hasLight = GL11.glGetBoolean(2896);
        GlStateManager.func_179123_a();
        GlStateManager.func_179094_E();
    }
    
    protected void loadGLState() {
        if (this.hasBlending) {
            GlStateManager.func_179147_l();
        }
        else {
            GlStateManager.func_179084_k();
        }
        if (this.hasLight) {
            GlStateManager.func_179145_e();
        }
        else {
            GlStateManager.func_179140_f();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179099_b();
    }
    
    @Override
    public float getAlpha() {
        return this.alpha;
    }
    
    @Override
    public void setAlpha(final float alpha) {
        this.alpha = alpha;
    }
    
    @Override
    public void show() {
        this.isRendering = true;
    }
    
    @Override
    public void hide() {
        this.isRendering = false;
    }
    
    @Override
    public boolean shouldRender() {
        return this.isRendering;
    }
    
    @Override
    public void handleMouseInput() {
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseClick(event);
        }
    }
    
    @Override
    public void onMouseDrag(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseDrag(event);
        }
    }
    
    @Override
    public void onMouseMove(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseMove(event);
        }
    }
    
    @Override
    public void onMouseRelease(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseRelease(event);
        }
    }
    
    @Override
    public void onMouseWheel(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseWheel(event);
        }
    }
    
    @Override
    public void onMouseEnter(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseEnter(event);
        }
    }
    
    @Override
    public void onMouseLeave(final MouseEvent event) {
        if (this.parent != null) {
            this.parent.onMouseLeave(event);
        }
    }
    
    @Override
    public void emit(final Signal signal, final Object... params) {
        if (this.parent != null) {
            this.parent.onWidgetEvent(this, signal, params);
        }
    }
    
    @Override
    public void onWidgetEvent(final IWidget srcwidget, final Signal signal, final Object... params) {
        if (this.parent != null) {
            this.parent.onWidgetEvent(srcwidget, signal, params);
        }
    }
}
