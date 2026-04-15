// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.baseelements;

import javax.annotation.Nullable;
import java.io.IOException;
import java.awt.Rectangle;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiPopUpDialogBase<E extends MGuiElementBase<E>> extends MGuiElementBase<E>
{
    protected int dragXOffset;
    protected int dragYOffset;
    protected boolean dragging;
    protected boolean closeOnOutsideClick;
    protected boolean closeOnScroll;
    protected boolean isVisible;
    protected boolean blockOutsideClicks;
    protected boolean closeOnCapturedClick;
    protected Rectangle dragZone;
    protected Runnable escapeCallback;
    
    public GuiPopUpDialogBase(final MGuiElementBase parent) {
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.dragging = false;
        this.closeOnOutsideClick = true;
        this.closeOnScroll = false;
        this.isVisible = false;
        this.blockOutsideClicks = false;
        this.closeOnCapturedClick = false;
        this.dragZone = null;
        this.escapeCallback = null;
        this.setParent(parent);
        if (parent.modularGui == null) {
            throw new RuntimeException("GuiPopUpDialogBase parent has must be initialized!");
        }
        this.applyGeneralElementData(parent.modularGui, parent.mc, parent.screenWidth, parent.screenHeight, parent.fontRenderer);
    }
    
    public GuiPopUpDialogBase(final int xPos, final int yPos, final MGuiElementBase parent) {
        super(xPos, yPos);
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.dragging = false;
        this.closeOnOutsideClick = true;
        this.closeOnScroll = false;
        this.isVisible = false;
        this.blockOutsideClicks = false;
        this.closeOnCapturedClick = false;
        this.dragZone = null;
        this.escapeCallback = null;
        this.setParent(parent);
        this.applyGeneralElementData(parent.modularGui, parent.mc, parent.screenWidth, parent.screenHeight, parent.fontRenderer);
    }
    
    public GuiPopUpDialogBase(final int xPos, final int yPos, final int xSize, final int ySize, final MGuiElementBase parent) {
        super(xPos, yPos, xSize, ySize);
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.dragging = false;
        this.closeOnOutsideClick = true;
        this.closeOnScroll = false;
        this.isVisible = false;
        this.blockOutsideClicks = false;
        this.closeOnCapturedClick = false;
        this.dragZone = null;
        this.escapeCallback = null;
        this.setParent(parent);
        this.applyGeneralElementData(parent.modularGui, parent.mc, parent.screenWidth, parent.screenHeight, parent.fontRenderer);
    }
    
    @Override
    public void addChildElements() {
        super.addChildElements();
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.closeOnOutsideClick && !this.isMouseOver(mouseX, mouseY)) {
            this.close();
            return true;
        }
        final boolean captured = super.mouseClicked(mouseX, mouseY, mouseButton);
        if (captured && this.closeOnCapturedClick) {
            this.close();
        }
        if (!captured && this.dragZone != null && this.dragZone.contains(mouseX - this.xPos(), mouseY - this.yPos())) {
            this.dragging = true;
            this.dragXOffset = mouseX - this.xPos();
            this.dragYOffset = mouseY - this.yPos();
        }
        return captured || this.blockOutsideClicks;
    }
    
    @Override
    public boolean allowMouseOver(final MGuiElementBase elementRequesting, final int mouseX, final int mouseY) {
        return true;
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.dragging) {
            final int xMove = mouseX - this.dragXOffset - this.xPos();
            final int yMove = mouseY - this.dragYOffset - this.yPos();
            this.translate(xMove, yMove);
        }
        return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick) || this.blockOutsideClicks;
    }
    
    @Override
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        this.dragging = false;
        return super.mouseReleased(mouseX, mouseY, state) || this.blockOutsideClicks;
    }
    
    @Override
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        if (this.closeOnScroll) {
            this.close();
        }
        return super.handleMouseScroll(mouseX, mouseY, scrollDirection) || this.blockOutsideClicks;
    }
    
    @Override
    protected boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            this.close();
            if (this.escapeCallback != null) {
                this.escapeCallback.run();
            }
            return true;
        }
        return super.keyTyped(typedChar, keyCode);
    }
    
    public E setCloseOnOutsideClick(final boolean closeOnOutsideClick) {
        this.closeOnOutsideClick = closeOnOutsideClick;
        return (E)this;
    }
    
    public E setCloseOnScroll(final boolean closeOnScroll) {
        this.closeOnScroll = closeOnScroll;
        return (E)this;
    }
    
    public E setDragZone(@Nullable final Rectangle rectangle) {
        this.dragZone = rectangle;
        return (E)this;
    }
    
    public E setDragZone(final int x, final int y, final int width, final int height) {
        this.dragZone = new Rectangle(x, y, width, height);
        return (E)this;
    }
    
    public E setDragBar(final int height) {
        return this.setDragZone(0, 0, this.xSize(), height);
    }
    
    public E setCloseOnCapturedClick(final boolean closeOnCapturedClick) {
        this.closeOnCapturedClick = closeOnCapturedClick;
        return (E)this;
    }
    
    public E setBlockOutsideClicks(final boolean blockOutsideClicks) {
        this.blockOutsideClicks = blockOutsideClicks;
        return (E)this;
    }
    
    public E setEscapeCallback(final Runnable escapeCallback) {
        this.escapeCallback = escapeCallback;
        return (E)this;
    }
    
    public void show(final int displayZLevel) {
        this.modularGui.getManager().add(this, displayZLevel);
        this.isVisible = true;
    }
    
    public void show() {
        final int pz = (this.getParent() == null) ? 100 : this.getParent().displayZLevel;
        this.show((pz >= 500) ? (pz + 50) : 500);
    }
    
    public void showCenter(final int displayZLevel) {
        this.show(displayZLevel);
        this.setXPos(this.screenWidth / 2 - this.xSize() / 2);
        this.setYPos(this.screenHeight / 2 - this.ySize() / 2);
    }
    
    public void showCenter() {
        final int pz = (this.getParent() == null) ? 100 : this.getParent().displayZLevel;
        this.showCenter((pz >= 500) ? (pz + 50) : 500);
    }
    
    public void showCenter(final MGuiElementBase centerOn, final int displayZLevel) {
        this.show(displayZLevel);
        this.setXPos(centerOn.xPos() + centerOn.xSize() / 2 - this.xSize() / 2);
        this.setYPos(centerOn.yPos() + centerOn.ySize() / 2 - this.ySize() / 2);
    }
    
    public void showCenter(final MGuiElementBase centerOn) {
        final int pz = (this.getParent() == null) ? 100 : this.getParent().displayZLevel;
        this.showCenter(centerOn, (pz >= 500) ? (pz + 50) : 500);
    }
    
    public void close() {
        this.modularGui.getManager().remove(this);
        this.isVisible = false;
    }
    
    public void toggleShown(final boolean centre, final int displayZLevel) {
        if (this.isVisible) {
            this.close();
        }
        else if (centre) {
            this.showCenter(displayZLevel);
        }
        else {
            this.show(displayZLevel);
        }
    }
    
    public void toggleShown(final boolean centre) {
        this.toggleShown(centre, 500);
    }
    
    public void toggleShown() {
        this.toggleShown(true);
    }
    
    public boolean isVisible() {
        return this.isVisible;
    }
}
