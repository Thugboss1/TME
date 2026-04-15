// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.io.IOException;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IScrollListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiScrollBar extends MGuiElementBase
{
    private double scrollPos;
    public int backColour;
    public int borderColour;
    public int scrollColour;
    public boolean horizontal;
    private boolean isDragging;
    public MGuiElementBase parentScrollable;
    public IScrollListener listener;
    protected double increment;
    protected double shiftIncrement;
    public double barSizeRatio;
    public int clickOffset;
    public double clickPos;
    
    public MGuiScrollBar(final IModularGui modularGui) {
        super(modularGui);
        this.scrollPos = 0.0;
        this.backColour = -16777216;
        this.borderColour = -1;
        this.scrollColour = -8947849;
        this.horizontal = false;
        this.isDragging = false;
        this.parentScrollable = null;
        this.listener = null;
        this.increment = 0.1;
        this.shiftIncrement = 0.2;
        this.barSizeRatio = 20.0;
        this.clickOffset = 0;
        this.clickPos = 0.0;
    }
    
    public MGuiScrollBar(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.scrollPos = 0.0;
        this.backColour = -16777216;
        this.borderColour = -1;
        this.scrollColour = -8947849;
        this.horizontal = false;
        this.isDragging = false;
        this.parentScrollable = null;
        this.listener = null;
        this.increment = 0.1;
        this.shiftIncrement = 0.2;
        this.barSizeRatio = 20.0;
        this.clickOffset = 0;
        this.clickPos = 0.0;
    }
    
    public MGuiScrollBar(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.scrollPos = 0.0;
        this.backColour = -16777216;
        this.borderColour = -1;
        this.scrollColour = -8947849;
        this.horizontal = false;
        this.isDragging = false;
        this.parentScrollable = null;
        this.listener = null;
        this.increment = 0.1;
        this.shiftIncrement = 0.2;
        this.barSizeRatio = 20.0;
        this.clickOffset = 0;
        this.clickPos = 0.0;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, 1.0, this.getBackColour(), this.getBorderColour());
        final double barWidth = this.horizontal ? (this.xSize / this.barSizeRatio) : (this.xSize - 2);
        final double barHeight = this.horizontal ? (this.ySize - 2) : (this.ySize / this.barSizeRatio);
        final double barXPos = this.horizontal ? (this.xPos + 1 + this.scrollPos * (this.xSize - 2 - barWidth)) : (this.xPos + 1);
        final double barYPos = this.horizontal ? (this.yPos + 1) : (this.yPos + 1 + this.scrollPos * (this.ySize - 2 - barHeight));
        this.drawColouredRect(barXPos, barYPos, barWidth, barHeight, this.getScrollColour());
    }
    
    @Override
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        if (this.isMouseOver(mouseX, mouseY) || (this.parentScrollable != null && this.parentScrollable.isMouseOver(mouseX, mouseY))) {
            final double increment = GuiScreen.func_146272_n() ? this.shiftIncrement : this.increment;
            this.setScrollPos(this.scrollPos + ((scrollDirection > 0) ? (-increment) : increment));
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            final double barWidth = this.horizontal ? (this.xSize / this.barSizeRatio) : (this.xSize - 2);
            final double barHeight = this.horizontal ? (this.ySize - 2) : (this.ySize / this.barSizeRatio);
            final double barXPos = this.horizontal ? (this.xPos + 1 + this.scrollPos * (this.xSize - 2 - barWidth)) : (this.xPos + 1);
            final double barYPos = this.horizontal ? (this.yPos + 1) : (this.yPos + 1 + this.scrollPos * (this.ySize - 2 - barHeight));
            if (GuiHelper.isInRect((int)barXPos, (int)barYPos, (int)barWidth, (int)barHeight, mouseX, mouseY)) {
                this.isDragging = true;
                this.clickOffset = (this.horizontal ? mouseX : mouseY);
                this.clickPos = this.scrollPos;
            }
            else {
                if (this.horizontal) {
                    final double pos = mouseX - this.xPos;
                    this.setScrollPos(pos / this.xSize);
                }
                else {
                    final double pos = mouseY - this.yPos;
                    this.setScrollPos(pos / this.ySize);
                }
                this.isDragging = true;
                this.clickOffset = (this.horizontal ? mouseX : mouseY);
                this.clickPos = this.scrollPos;
            }
        }
        return false;
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.isDragging) {
            final double barWidth = this.horizontal ? (this.xSize / this.barSizeRatio) : (this.xSize - 2);
            final double barHeight = this.horizontal ? (this.ySize - 2) : (this.ySize / this.barSizeRatio);
            if (this.horizontal) {
                final int movement = mouseX - this.clickOffset;
                final double pos = this.clickPos + movement / (this.xSize - barWidth);
                this.setScrollPos(pos);
            }
            else {
                final int movement = mouseY - this.clickOffset;
                final double pos = this.clickPos + movement / (this.ySize - barHeight);
                this.setScrollPos(pos);
            }
        }
        return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    @Override
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        this.isDragging = false;
        return super.mouseReleased(mouseX, mouseY, state);
    }
    
    public double getScrollPos() {
        return this.scrollPos;
    }
    
    public MGuiScrollBar setScrollPos(double scrollPos) {
        if (scrollPos > 1.0) {
            scrollPos = 1.0;
        }
        else if (scrollPos < 0.0) {
            scrollPos = 0.0;
        }
        this.scrollPos = scrollPos;
        if (this.listener != null) {
            this.listener.scrollBarMoved(this.scrollPos);
        }
        return this;
    }
    
    public MGuiScrollBar setListener(final IScrollListener listener) {
        this.listener = listener;
        return this;
    }
    
    public void setIncrements(final double increment, final double shiftIncrement) {
        this.increment = increment;
        this.shiftIncrement = shiftIncrement;
    }
    
    public int getBackColour() {
        return this.backColour;
    }
    
    public int getBorderColour() {
        return this.borderColour;
    }
    
    public int getScrollColour() {
        return this.scrollColour;
    }
    
    public MGuiScrollBar setBarSizeRatio(final double barSizeRatio) {
        this.barSizeRatio = barSizeRatio;
        return this;
    }
}
