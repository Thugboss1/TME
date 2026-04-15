// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.io.IOException;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiPopUpDialog extends MGuiElementBase
{
    public final MGuiElementBase parent;
    public boolean closeOnOutsideClick;
    public boolean closeOnCapturedClick;
    public boolean dragging;
    public int dragXOffset;
    public int dragYOffset;
    public boolean canDrag;
    public int dragZoneSize;
    
    public MGuiPopUpDialog(final IModularGui modularGui, final MGuiElementBase parent) {
        super(modularGui);
        this.closeOnOutsideClick = true;
        this.closeOnCapturedClick = false;
        this.dragging = false;
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.canDrag = false;
        this.dragZoneSize = 10;
        this.parent = parent;
        this.mc = parent.mc;
        this.fontRenderer = parent.fontRenderer;
    }
    
    public MGuiPopUpDialog(final IModularGui modularGui, final int xPos, final int yPos, final MGuiElementBase parent) {
        super(modularGui, xPos, yPos);
        this.closeOnOutsideClick = true;
        this.closeOnCapturedClick = false;
        this.dragging = false;
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.canDrag = false;
        this.dragZoneSize = 10;
        this.parent = parent;
        this.mc = parent.mc;
        this.fontRenderer = parent.fontRenderer;
    }
    
    public MGuiPopUpDialog(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final MGuiElementBase parent) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.closeOnOutsideClick = true;
        this.closeOnCapturedClick = false;
        this.dragging = false;
        this.dragXOffset = 0;
        this.dragYOffset = 0;
        this.canDrag = false;
        this.dragZoneSize = 10;
        this.parent = parent;
        this.mc = parent.mc;
        this.fontRenderer = parent.fontRenderer;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.closeOnOutsideClick && !this.isMouseOver(mouseX, mouseY)) {
            this.close();
            return true;
        }
        if (this.canDrag && GuiHelper.isInRect(this.xPos, this.yPos, this.xSize, this.dragZoneSize, mouseX, mouseY)) {
            this.dragging = true;
            this.dragXOffset = mouseX - this.xPos;
            this.dragYOffset = mouseY - this.yPos;
        }
        final boolean flag = super.mouseClicked(mouseX, mouseY, mouseButton);
        if (flag && this.closeOnCapturedClick) {
            this.close();
        }
        return flag;
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.dragging) {
            final int xMove = mouseX - this.dragXOffset - this.xPos;
            final int yMove = mouseY - this.dragYOffset - this.yPos;
            this.moveBy(xMove, yMove);
        }
        return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    @Override
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        this.dragging = false;
        return super.mouseReleased(mouseX, mouseY, state);
    }
    
    public MGuiPopUpDialog setCloseOnOutsideClick(final boolean closeOnOutsideClick) {
        this.closeOnOutsideClick = closeOnOutsideClick;
        return this;
    }
    
    public MGuiPopUpDialog setCanDrag(final boolean canDrag) {
        this.canDrag = canDrag;
        return this;
    }
    
    public MGuiPopUpDialog setCloseOnCapturedClick(final boolean closeOnCapturedClick) {
        this.closeOnCapturedClick = closeOnCapturedClick;
        return this;
    }
    
    public void show() {
        this.modularGui.getManager().add(this, this.parent.displayLevel + 1);
    }
    
    public void close() {
        this.modularGui.getManager().remove(this);
    }
}
