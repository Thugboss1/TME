// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import java.io.IOException;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import java.util.function.Supplier;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiDraggable extends MGuiElementBase<GuiDraggable>
{
    protected int dragXOffset;
    protected int dragYOffset;
    protected boolean dragging;
    protected Supplier<Boolean> canDrag;
    protected PositionValidator dragZoneValidator;
    protected int dragBarHeight;
    protected Runnable onMovedCallback;
    protected PositionRestraint positionRestraint;
    
    public GuiDraggable() {
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.dragging = false;
        this.canDrag = (() -> true);
        this.dragZoneValidator = null;
        this.dragBarHeight = 20;
        this.onMovedCallback = null;
        this.positionRestraint = MGuiElementBase::normalizePosition;
    }
    
    public void setCanDrag(final Supplier<Boolean> canDrag) {
        this.canDrag = canDrag;
    }
    
    public void setDragBarHeight(final int dragBarHeight) {
        this.dragBarHeight = dragBarHeight;
    }
    
    public void setDragZoneValidator(final PositionValidator dragZoneValidator) {
        this.dragZoneValidator = dragZoneValidator;
    }
    
    public void setOnMovedCallback(final Runnable onMovedCallback) {
        this.onMovedCallback = onMovedCallback;
    }
    
    public void setPositionRestraint(final PositionRestraint positionRestraint) {
        this.positionRestraint = positionRestraint;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final boolean captured = super.mouseClicked(mouseX, mouseY, mouseButton);
        if (!captured && this.canDrag.get()) {
            if (this.dragZoneValidator != null) {
                if (!this.dragZoneValidator.validate(mouseX, mouseY)) {
                    return captured;
                }
            }
            else if (!GuiHelper.isInRect(this.xPos(), this.yPos(), this.xSize(), this.dragBarHeight, mouseX, mouseY)) {
                return captured;
            }
            this.dragging = true;
            this.dragXOffset = mouseX - this.xPos();
            this.dragYOffset = mouseY - this.yPos();
        }
        return captured;
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.dragging) {
            final int xMove = mouseX - this.dragXOffset - this.xPos();
            final int yMove = mouseY - this.dragYOffset - this.yPos();
            this.translate(xMove, yMove);
            this.validatePosition();
            if (this.onMovedCallback != null) {
                this.onMovedCallback.run();
            }
        }
        return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    @Override
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        this.dragging = false;
        return super.mouseReleased(mouseX, mouseY, state);
    }
    
    @Override
    public void reloadElement() {
        super.reloadElement();
        if (this.xSize() > 0 && this.ySize() > 0) {
            this.validatePosition();
        }
    }
    
    private void validatePosition() {
        final int x = this.xPos();
        final int y = this.yPos();
        this.positionRestraint.restrainPosition(this);
        if ((x != this.xPos() || y != this.yPos()) && this.onMovedCallback != null) {
            this.onMovedCallback.run();
        }
    }
    
    public interface PositionValidator
    {
        boolean validate(final int p0, final int p1);
    }
    
    public interface PositionRestraint
    {
        void restrainPosition(final GuiDraggable p0);
    }
}
