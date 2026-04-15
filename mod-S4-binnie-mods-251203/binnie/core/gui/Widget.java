// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.RenderStage;
import java.util.LinkedList;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.api.gui.events.OnEventHandler;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.events.EventWidget;
import binnie.core.api.gui.ITopLevelWidget;
import java.util.Iterator;
import binnie.core.gui.geometry.Point;
import java.util.ArrayList;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventHandler;
import java.util.Collection;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.IWidgetAttribute;
import java.util.List;
import binnie.core.api.gui.IArea;
import javax.annotation.Nullable;
import binnie.core.api.gui.IWidget;

public class Widget implements IWidget
{
    @Nullable
    private IWidget parent;
    @Nullable
    private IArea cropArea;
    @Nullable
    private IWidget cropWidget;
    private boolean cropped;
    private int color;
    private final List<IWidget> children;
    private final List<IWidgetAttribute> attributes;
    protected IPoint position;
    protected IPoint size;
    private IPoint offset;
    private final Collection<EventHandler<? extends Event>> eventHandlers;
    private boolean visible;
    
    public Widget(@Nullable final IWidget parent) {
        this.children = new ArrayList<IWidget>();
        this.attributes = new ArrayList<IWidgetAttribute>();
        this.position = Point.ZERO;
        this.size = Point.ZERO;
        this.offset = Point.ZERO;
        this.cropped = false;
        this.color = 16777215;
        this.eventHandlers = new ArrayList<EventHandler<? extends Event>>();
        this.visible = true;
        this.setParent(parent);
    }
    
    @Override
    public boolean hasAttribute(final IWidgetAttribute attribute) {
        return this.attributes.contains(attribute);
    }
    
    public boolean addAttribute(final IWidgetAttribute attribute) {
        return this.attributes.add(attribute);
    }
    
    protected final void setParent(@Nullable final IWidget parent) {
        this.parent = parent;
        if (parent != null) {
            parent.addChild(this);
        }
    }
    
    @Override
    public void deleteChild(final IWidget child) {
        if (child == null) {
            return;
        }
        child.delete();
        this.children.remove(child);
    }
    
    public final void deleteAllChildren() {
        while (!this.children.isEmpty()) {
            this.deleteChild(this.children.get(0));
        }
    }
    
    @Override
    public void addChild(final IWidget child) {
        if (child == null) {
            return;
        }
        final IWidget topWidget = this.getTopChild();
        if (topWidget != null && topWidget.hasAttribute(Attribute.ALWAYS_ON_TOP)) {
            this.children.add(this.children.size() - 1, child);
        }
        else {
            this.children.add(child);
        }
    }
    
    @Nullable
    protected IWidget getFirstChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        return this.children.get(0);
    }
    
    @Override
    public final List<IWidget> getChildren() {
        return this.children;
    }
    
    @Nullable
    @Override
    public <W extends IWidget> W getWidget(final Class<W> widgetClass) {
        for (final IWidget child : this.getChildren()) {
            if (widgetClass.isInstance(child)) {
                return widgetClass.cast(child);
            }
            final W found = child.getWidget(widgetClass);
            if (found != null) {
                return found;
            }
        }
        return null;
    }
    
    @Nullable
    public IWidget getTopChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        final int childrenCount = this.getChildren().size();
        return this.children.get(childrenCount - 1);
    }
    
    @Nullable
    @Override
    public IWidget getParent() {
        return this.parent;
    }
    
    @Override
    public final ITopLevelWidget getTopParent() {
        if (this.parent == null) {
            return (ITopLevelWidget)this;
        }
        return this.parent.getTopParent();
    }
    
    @Override
    public final void setPosition(final IPoint position) {
        if (!position.equals(this.position)) {
            this.position = new Point(position);
            this.callEvent(new EventWidget.ChangePosition(this));
        }
    }
    
    @Override
    public final IPoint getPosition() {
        return this.position.add(this.offset);
    }
    
    @Override
    public final IPoint getSize() {
        return this.size;
    }
    
    @Override
    public final IArea getArea() {
        return new Area(Point.ZERO, this.getSize());
    }
    
    @Nullable
    @Override
    public final IArea getCroppedZone() {
        return this.cropArea;
    }
    
    @Override
    public final void setCroppedZone(final IWidget relative, final IArea area) {
        this.cropArea = area;
        this.cropped = true;
        this.cropWidget = relative;
    }
    
    @Override
    public final IPoint getAbsolutePosition() {
        final IWidget parent = this.getParent();
        return (parent == null) ? this.getPosition() : parent.getAbsolutePosition().add(this.getPosition());
    }
    
    public final void setSize(final IPoint vector) {
        if (!vector.equals(this.size)) {
            this.size = new Point(vector);
            this.callEvent(new EventWidget.ChangeSize(this));
        }
    }
    
    @Override
    public final void setOffset(final IPoint vector) {
        if (vector != this.offset) {
            this.offset = new Point(vector);
            this.callEvent(new EventWidget.ChangeOffset(this));
        }
    }
    
    public final int getXPos() {
        return this.getPosition().xPos();
    }
    
    @Override
    public final int getYPos() {
        return this.getPosition().yPos();
    }
    
    @Override
    public final int getWidth() {
        return this.getSize().xPos();
    }
    
    @Override
    public final int getHeight() {
        return this.getSize().yPos();
    }
    
    @Override
    public final int getColor() {
        return this.color;
    }
    
    @Override
    public final void setColor(final int colour) {
        if (this.color != colour) {
            this.color = colour;
            this.callEvent(new EventWidget.ChangeColour(this));
        }
    }
    
    @Override
    public boolean canFocus() {
        return this.hasAttribute(Attribute.CAN_FOCUS);
    }
    
    @Override
    public <E extends Event> void addEventHandler(final Class<? super E> eventClass, final OnEventHandler<E> handler) {
        this.eventHandlers.add(new EventHandler<Event>((Class<? super Event>)eventClass, (OnEventHandler<Event>)handler));
    }
    
    @Override
    public <E extends Event> void addEventHandler(final Class<? super E> eventClass, final EventHandlerOrigin origin, final IWidget relative, final OnEventHandler<E> handler) {
        this.eventHandlers.add(new EventHandler<Event>((Class<? super Event>)eventClass, origin, relative, (OnEventHandler<Event>)handler));
    }
    
    @Override
    public <E extends Event> void addSelfEventHandler(final Class<? super E> eventClass, final OnEventHandler<E> handler) {
        this.eventHandlers.add(new EventHandler<Event>((Class<? super Event>)eventClass, EventHandlerOrigin.SELF, this, (OnEventHandler<Event>)handler));
    }
    
    public void callEvent(final Event event) {
        this.getTopParent().receiveEvent(event);
    }
    
    @Override
    public void receiveEvent(final Event event) {
        for (final EventHandler<? extends Event> handler : this.eventHandlers) {
            if (handler.handles(event)) {
                handler.onEvent((Event)event);
            }
        }
        final List<IWidget> children = new LinkedList<IWidget>(this.getChildren());
        for (final IWidget child : children) {
            child.receiveEvent(event);
        }
    }
    
    @Override
    public boolean canMouseOver() {
        return this.hasAttribute(Attribute.MOUSE_OVER);
    }
    
    public IPoint getMousePosition() {
        return this.getTopParent().getAbsoluteMousePosition();
    }
    
    @Override
    public final IPoint getRelativeMousePosition() {
        final IWidget parent = this.getParent();
        return (parent == null) ? this.getMousePosition() : parent.getRelativeMousePosition().sub(this.getPosition());
    }
    
    @Override
    public final boolean calculateIsMouseOver() {
        final IPoint mouse = this.getRelativeMousePosition();
        if (!this.cropped || this.cropArea == null) {
            return this.isMouseOverWidget(mouse);
        }
        final IWidget cropRelative = (this.cropWidget != null) ? this.cropWidget : this;
        final IPoint pos = Point.sub(cropRelative.getAbsolutePosition(), this.getAbsolutePosition());
        final IPoint size = new Point(this.cropArea.size().xPos(), this.cropArea.size().yPos());
        final boolean inCrop = mouse.xPos() > pos.xPos() && mouse.yPos() > pos.yPos() && mouse.xPos() < pos.xPos() + size.xPos() && mouse.yPos() < pos.yPos() + size.yPos();
        return inCrop && this.isMouseOverWidget(mouse);
    }
    
    public boolean isMouseOverWidget(final IPoint relativeMouse) {
        return this.getArea().contains(relativeMouse);
    }
    
    public final boolean isMouseOver() {
        return this.getTopParent().isMouseOver(this);
    }
    
    @Override
    public boolean isCroppedWidet() {
        return this.cropped;
    }
    
    @Override
    public final IWidget getCropWidget() {
        return (this.cropWidget == null) ? this : this.cropWidget;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public final void render(final int guiWidth, final int guiHeight) {
        if (!this.isVisible()) {
            return;
        }
        CraftGUI.RENDER.preRender(this, guiWidth, guiHeight);
        this.onRender(RenderStage.PRE_CHILDREN, guiWidth, guiHeight);
        for (final IWidget widget : this.getChildren()) {
            widget.render(guiWidth, guiHeight);
        }
        for (final IWidget widget : this.getChildren()) {
            CraftGUI.RENDER.preRender(widget, guiWidth, guiHeight);
            widget.onRender(RenderStage.POST_SIBLINGS, guiWidth, guiHeight);
            CraftGUI.RENDER.postRender(widget);
        }
        this.onRender(RenderStage.POST_CHILDREN, guiWidth, guiHeight);
        CraftGUI.RENDER.postRender(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRender(final RenderStage stage, final int guiWidth, final int guiHeight) {
        if (stage == RenderStage.PRE_CHILDREN) {
            this.onRenderBackground(guiWidth, guiHeight);
        }
        if (stage == RenderStage.POST_CHILDREN) {
            this.onRenderForeground(guiWidth, guiHeight);
        }
        if (stage == RenderStage.POST_SIBLINGS) {
            this.onRenderOverlay();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
    }
    
    @SideOnly(Side.CLIENT)
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
    }
    
    @SideOnly(Side.CLIENT)
    public void onRenderOverlay() {
    }
    
    @Override
    public boolean isEnabled() {
        final IWidget parent = this.getParent();
        return parent == null || parent.isEnabled();
    }
    
    @Override
    public final void show() {
        this.visible = true;
        this.callEvent(new EventWidget.Show(this));
    }
    
    @Override
    public final void hide() {
        this.visible = false;
        this.callEvent(new EventWidget.Hide(this));
    }
    
    @Override
    public final boolean isVisible() {
        if (this.visible) {
            final IWidget parent = this.getParent();
            return parent == null || (parent.isVisible() && parent.isChildVisible(this));
        }
        return false;
    }
    
    @Override
    public boolean isChildVisible(final IWidget child) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void onUpdateClient() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public final void updateClient() {
        if (!this.isVisible()) {
            return;
        }
        if (this.getTopParent() == this) {
            ((ITopLevelWidget)this).updateTopLevel();
        }
        this.onUpdateClient();
        for (final IWidget widget : this.getChildren()) {
            widget.updateClient();
        }
    }
    
    @Override
    public final void delete() {
        this.getTopParent().widgetDeleted(this);
    }
    
    public IWidget getWidget() {
        return this;
    }
}
