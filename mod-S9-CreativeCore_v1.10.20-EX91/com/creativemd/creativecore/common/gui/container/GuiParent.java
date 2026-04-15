// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.container;

import com.creativemd.creativecore.common.gui.event.gui.GuiToolTipEvent;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlClickEvent;
import com.creativemd.creativecore.common.gui.controls.gui.GuiFocusControl;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.math.Vec3d;
import com.creativemd.creativecore.common.gui.CoreControl;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.Rect;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import java.util.List;
import java.util.ArrayList;
import com.creativemd.creativecore.common.gui.GuiControl;

public abstract class GuiParent extends GuiControl implements IControlParent
{
    public ArrayList<GuiControl> controls;
    protected int lastRenderedHeight;
    
    public GuiParent(final String name, final int x, final int y, final int width, final int height) {
        super(name, x, y, width, height);
        this.controls = new ArrayList<GuiControl>();
        this.lastRenderedHeight = 0;
    }
    
    @Override
    public List getControls() {
        return this.controls;
    }
    
    @Override
    public void refreshControls() {
        for (int i = 0; i < this.controls.size(); ++i) {
            this.updateControl(this.controls.get(i), i);
        }
    }
    
    public void updateControl(final GuiControl control, final int id) {
        control.parent = this;
        control.setID(id);
    }
    
    public void addControl(final GuiControl control) {
        this.updateControl(control, this.controls.size());
        this.controls.add(control);
    }
    
    public boolean removeControl(final GuiControl control) {
        final int index = this.controls.indexOf(control);
        if (index != -1) {
            this.controls.remove(index);
            for (int i = index; i < this.controls.size(); ++i) {
                this.updateControl(control, i);
            }
            return true;
        }
        return false;
    }
    
    public SubGui getOrigin() {
        if (this.parent instanceof SubGui) {
            return (SubGui)this.parent;
        }
        if (this.parent != null) {
            return ((GuiParent)this.parent).getOrigin();
        }
        return null;
    }
    
    public float getScaleFactor() {
        return 1.0f;
    }
    
    public double getOffsetY() {
        return 0.0;
    }
    
    public double getOffsetX() {
        return 0.0;
    }
    
    public boolean shouldRenderControl(final GuiControl control, final int index) {
        return true;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height, final Rect relativeMaximumRect) {
        GlStateManager.func_179086_m(256);
        final float scale = this.getScaleFactor();
        final double xOffset = this.getOffsetX();
        final double yOffset = this.getOffsetY();
        final Rect newRect = relativeMaximumRect.mergeRects(this.getRect());
        this.lastRenderedHeight = 0;
        newRect.scale(scale);
        for (int i = this.controls.size() - 1; i >= 0; --i) {
            final GuiControl control = this.controls.get(i);
            if (this.shouldRenderControl(control, i)) {
                if (control.visible && (control.canOverlap() || control.isVisibleInsideRect((int)(-xOffset), (int)(-yOffset), width, height, scale))) {
                    if (control.canOverlap()) {
                        GL11.glDisable(2960);
                    }
                    else {
                        GL11.glEnable(2960);
                        this.prepareContentStencil(helper, newRect);
                        GL11.glStencilOp(7680, 7680, 7680);
                        GL11.glStencilFunc(514, 1, 1);
                    }
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(xOffset, yOffset, 0.0);
                    control.renderControl(helper, scale, control.canOverlap() ? GuiControl.getScreenRect() : newRect.getOffsetRect((int)(-xOffset) - control.posX - control.getContentOffset(), (int)(-yOffset) - control.posY - control.getContentOffset()));
                    GlStateManager.func_179121_F();
                    GL11.glDisable(2960);
                }
                this.lastRenderedHeight = (int)Math.max((float)this.lastRenderedHeight, (control.posY + control.height) * scale);
            }
        }
        GL11.glEnable(2960);
        this.prepareContentStencil(helper, newRect);
        GL11.glStencilOp(7680, 7680, 7680);
        GL11.glStencilFunc(514, 1, 1);
        this.renderContent(helper, style, width, height);
        GL11.glDisable(2960);
    }
    
    @Override
    public CoreControl get(final String name) {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            if (control.is(name)) {
                return control;
            }
            if (control instanceof IControlParent) {
                final CoreControl tempcontrol = ((IControlParent)control).get(name);
                if (tempcontrol != null) {
                    return tempcontrol;
                }
            }
        }
        return null;
    }
    
    @Override
    public boolean has(final String name) {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            if (control.name.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isMouseOver() {
        return this.parent == null || super.isMouseOver();
    }
    
    @Override
    public Vec3d getMousePos() {
        if (this.parent != null) {
            return this.getParent().getMousePos().func_72441_c(-this.getContentOffset() - this.getOffsetX() - this.posX, -this.getContentOffset() - this.getOffsetY() - this.posY, 0.0);
        }
        final ScaledResolution scaledresolution = new ScaledResolution(GuiParent.mc);
        final int i = scaledresolution.func_78326_a();
        final int j = scaledresolution.func_78328_b();
        int x = Mouse.getX() * i / GuiParent.mc.field_71443_c;
        int y = j - Mouse.getY() * j / GuiParent.mc.field_71440_d - 1;
        final int movex = (i - this.width) / 2;
        final int movey = (j - this.height) / 2;
        x -= movex;
        y -= movey;
        return new Vec3d(x - this.getContentOffset() - this.getOffsetX(), y - this.getContentOffset() - this.getOffsetY(), 0.0);
    }
    
    public boolean isAnyControlFocused() {
        return this.getFocusedControl(true) != null;
    }
    
    public GuiControl getFocusedControl(final boolean parent) {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            if (control instanceof GuiParent) {
                final GuiControl focused = ((GuiParent)control).getFocusedControl(false);
                if (focused != null) {
                    return focused;
                }
            }
            if (control instanceof GuiFocusControl && ((GuiFocusControl)control).focused) {
                return control;
            }
        }
        if (parent && this.getParent() != null) {
            return this.getParent().getFocusedControl(true);
        }
        return null;
    }
    
    @Override
    public void onOpened() {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            control.parent = this;
            control.onOpened();
        }
        this.refreshControls();
    }
    
    @Override
    public void onClosed() {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            control.onClosed();
        }
    }
    
    @Override
    public void onTick() {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            control.onTick();
        }
    }
    
    @Override
    public void onLoseFocus() {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            control.onLoseFocus();
        }
    }
    
    @Override
    public boolean mouseScrolled(final int x, final int y, final int scrolled) {
        final Vec3d mouse = this.getMousePos();
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            final Vec3d pos = control.rotateMouseVec(mouse);
            if (control.isInteractable() && control.isMouseOver((int)pos.field_72450_a, (int)pos.field_72448_b) && control.mouseScrolled((int)pos.field_72450_a, (int)pos.field_72448_b, scrolled)) {
                return true;
            }
        }
        return false;
    }
    
    protected void clickControl(final GuiControl control, final int x, final int y, final int button) {
        this.raiseEvent(new GuiControlClickEvent(control, x, y, button));
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        boolean result = false;
        final Vec3d mouse = this.getMousePos();
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            final Vec3d pos = control.rotateMouseVec(mouse);
            if (!result && control.isInteractable() && control.isMouseOver((int)pos.field_72450_a, (int)pos.field_72448_b) && control.mousePressed((int)pos.field_72450_a, (int)pos.field_72448_b, button)) {
                this.clickControl(control, x, y, button);
                result = true;
            }
            else {
                control.onLoseFocus();
            }
        }
        return result;
    }
    
    @Override
    public void mouseMove(final int x, final int y, final int button) {
        final Vec3d mouse = this.getMousePos();
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            final Vec3d pos = control.rotateMouseVec(mouse);
            if (control.isInteractable()) {
                control.mouseMove((int)pos.field_72450_a, (int)pos.field_72448_b, button);
            }
        }
    }
    
    @Override
    public void mouseDragged(final int x, final int y, final int button, final long time) {
        final Vec3d mouse = this.getMousePos();
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            final Vec3d pos = control.rotateMouseVec(mouse);
            if (control.isInteractable()) {
                control.mouseDragged((int)pos.field_72450_a, (int)pos.field_72448_b, button, time);
            }
        }
    }
    
    @Override
    public void mouseReleased(final int x, final int y, final int button) {
        final Vec3d mouse = this.getMousePos();
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            final Vec3d pos = control.rotateMouseVec(mouse);
            if (control.isInteractable()) {
                control.mouseReleased((int)pos.field_72450_a, (int)pos.field_72448_b, button);
            }
        }
    }
    
    @Override
    public boolean onKeyPressed(final char character, final int key) {
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            if (control.isInteractable() && control.onKeyPressed(character, key)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public GuiToolTipEvent getToolTipEvent() {
        GuiToolTipEvent event = super.getToolTipEvent();
        if (event != null) {
            return event;
        }
        final Vec3d mouse = this.getMousePos();
        for (int i = 0; i < this.controls.size(); ++i) {
            final GuiControl control = this.controls.get(i);
            final Vec3d pos = control.rotateMouseVec(mouse);
            if (control.isInteractable() && control.isMouseOver((int)pos.field_72450_a, (int)pos.field_72448_b)) {
                event = control.getToolTipEvent();
                if (event != null) {
                    return event;
                }
            }
        }
        return null;
    }
}
