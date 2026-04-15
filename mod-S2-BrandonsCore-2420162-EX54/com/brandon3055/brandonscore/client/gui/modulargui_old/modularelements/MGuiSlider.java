// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.io.IOException;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiSlider extends MGuiElementBase
{
    public IMGuiListener listener;
    public double position;
    public boolean horizontal;
    private boolean isDragging;
    public int barColour;
    public int sliderColour;
    public int backFillColour;
    public int backBorderColour;
    public double backBorderWidth;
    protected double increment;
    protected double shiftIncrement;
    protected double barSize;
    
    public MGuiSlider(final IModularGui modularGui) {
        super(modularGui);
        this.position = 0.0;
        this.horizontal = false;
        this.isDragging = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.backFillColour = 0;
        this.backBorderColour = 0;
        this.backBorderWidth = 1.0;
        this.increment = 0.01;
        this.shiftIncrement = 0.1;
        this.barSize = 1.0;
        this.barSize = (this.horizontal ? (this.xSize / 15.0) : (this.ySize / 15.0));
    }
    
    public MGuiSlider(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.position = 0.0;
        this.horizontal = false;
        this.isDragging = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.backFillColour = 0;
        this.backBorderColour = 0;
        this.backBorderWidth = 1.0;
        this.increment = 0.01;
        this.shiftIncrement = 0.1;
        this.barSize = 1.0;
        this.barSize = (this.horizontal ? (this.xSize / 15.0) : (this.ySize / 15.0));
    }
    
    public MGuiSlider(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.position = 0.0;
        this.horizontal = false;
        this.isDragging = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.backFillColour = 0;
        this.backBorderColour = 0;
        this.backBorderWidth = 1.0;
        this.increment = 0.01;
        this.shiftIncrement = 0.1;
        this.barSize = 1.0;
        this.barSize = (this.horizontal ? (xSize / 15.0) : (ySize / 15.0));
    }
    
    @Override
    public void initElement() {
        super.initElement();
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.horizontal) {
            this.drawColouredRect(this.xPos, this.yPos + this.ySize / 2.0 - 0.5, this.xSize, 1.0, this.barColour);
            this.drawColouredRect(this.xPos, this.yPos, 1.0, this.ySize, this.barColour);
            this.drawColouredRect(this.xPos + this.xSize - 1, this.yPos, 1.0, this.ySize, this.barColour);
        }
        else {
            this.drawColouredRect(this.xPos + this.xSize / 2.0 - 0.5, this.yPos, 1.0, this.ySize, this.barColour);
            this.drawColouredRect(this.xPos, this.yPos, this.xSize, 1.0, this.barColour);
            this.drawColouredRect(this.xPos, this.yPos + this.ySize - 1, this.xSize, 1.0, this.barColour);
        }
        final double barWidth = this.horizontal ? this.barSize : this.xSize;
        final double barHeight = this.horizontal ? this.ySize : this.barSize;
        final double barXPos = this.horizontal ? (this.xPos + 1 + this.position * (this.xSize - 2 - barWidth)) : this.xPos;
        final double barYPos = this.horizontal ? this.yPos : (this.yPos + 1 + this.position * (this.ySize - 2 - barHeight));
        this.drawBorderedRect(barXPos, barYPos, barWidth, barHeight, 0.5, this.sliderColour, MGuiElementBase.mixColours(this.sliderColour, 4210752, true));
    }
    
    @Override
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        if (this.isMouseOver(mouseX, mouseY)) {
            final double increment = GuiScreen.func_146272_n() ? this.shiftIncrement : this.increment;
            this.setPos(this.position + ((scrollDirection > 0) ? (-increment) : increment));
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            final double barWidth = this.horizontal ? this.barSize : (this.xSize - 2);
            final double barHeight = this.horizontal ? (this.ySize - 2) : this.barSize;
            final double barXPos = this.horizontal ? (this.xPos + 1 + this.position * (this.xSize - 2 - barWidth)) : (this.xPos + 1);
            final double barYPos = this.horizontal ? (this.yPos + 1) : (this.yPos + 1 + this.position * (this.ySize - 2 - barHeight));
            if (GuiHelper.isInRect((int)barXPos, (int)barYPos, (int)barWidth, (int)barHeight, mouseX, mouseY)) {
                this.isDragging = true;
            }
            else {
                if (this.horizontal) {
                    final double pos = mouseX - this.xPos - barWidth / 2.0;
                    this.setPos(pos / this.xSize);
                }
                else {
                    final double pos = mouseY - this.yPos - barHeight / 2.0;
                    this.setPos(pos / this.ySize);
                }
                this.isDragging = true;
            }
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        if (this.isDragging) {
            final double barWidth = this.horizontal ? this.barSize : (this.xSize - 2);
            final double barHeight = this.horizontal ? (this.ySize - 2) : this.barSize;
            if (this.horizontal) {
                final double pos = mouseX - this.xPos - barWidth / 2.0;
                this.setPos(pos / (this.xSize - barWidth));
            }
            else {
                final double pos = mouseY - this.yPos - barHeight / 2.0;
                this.setPos(pos / (this.ySize - barHeight));
            }
        }
        return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    @Override
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        this.isDragging = false;
        return super.mouseReleased(mouseX, mouseY, state);
    }
    
    public MGuiSlider setListener(final IMGuiListener listener) {
        this.listener = listener;
        return this;
    }
    
    public MGuiSlider setColours(final int barColour, final int sliderColour) {
        this.barColour = barColour;
        this.sliderColour = sliderColour;
        return this;
    }
    
    public MGuiSlider setBackground(final int backFillColour, final int backBorderColour, final int backBourderWidth) {
        this.backFillColour = backFillColour;
        this.backBorderColour = backBorderColour;
        this.backBorderWidth = backBourderWidth;
        return this;
    }
    
    public MGuiSlider setIncrements(final double increment, final double shiftIncrement) {
        this.increment = increment;
        this.shiftIncrement = shiftIncrement;
        return this;
    }
    
    public MGuiSlider setHorizontal(final boolean horizontal) {
        this.horizontal = horizontal;
        this.barSize = (horizontal ? (this.xSize / 15.0) : (this.ySize / 15.0));
        return this;
    }
    
    public MGuiSlider setBarSize(final double barSize) {
        this.barSize = barSize;
        return this;
    }
    
    public double getPos() {
        return this.position;
    }
    
    public void setPos(double scrollPos) {
        if (scrollPos > 1.0) {
            scrollPos = 1.0;
        }
        else if (scrollPos < 0.0) {
            scrollPos = 0.0;
        }
        this.position = scrollPos;
        if (this.listener != null) {
            this.listener.onMGuiEvent("SLIDER_MOVE", this);
        }
    }
}
