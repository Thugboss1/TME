// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiColourProvider;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiBorderedRect extends MGuiElementBase<GuiBorderedRect>
{
    private GuiColourProvider.HoverColour<Integer> fillColour;
    private GuiColourProvider.HoverColour<Integer> borderColour;
    public double borderWidth;
    
    public GuiBorderedRect() {
        this.borderWidth = 1.0;
    }
    
    public GuiBorderedRect(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.borderWidth = 1.0;
    }
    
    public GuiBorderedRect(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.borderWidth = 1.0;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final boolean hovering = this.isMouseOver(mouseX, mouseY);
        this.drawBorderedRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), this.borderWidth, this.getFillColour(hovering), this.getBorderColour(hovering));
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public GuiBorderedRect setColours(final int fill, final int fillHover, final int border, final int borderHover) {
        this.setFillColours(fill, fillHover);
        this.setBorderColours(border, borderHover);
        return this;
    }
    
    public GuiBorderedRect setColours(final int fill, final int border) {
        this.setFillColour(fill);
        this.setBorderColour(border);
        return this;
    }
    
    public GuiBorderedRect setBorderColourGetter(final GuiColourProvider.HoverColour<Integer> rectBorderColour) {
        this.borderColour = rectBorderColour;
        return this;
    }
    
    public GuiBorderedRect setBorderColours(final int border, final int borderHover) {
        this.setBorderColourGetter(hovering -> hovering ? borderHover : border);
        return this;
    }
    
    public GuiBorderedRect setBorderColour(final int border) {
        if (this.borderColour != null) {
            final int hover = this.borderColour.getColour(true);
            this.setBorderColourGetter(hovering -> hovering ? hover : border);
        }
        this.setBorderColourGetter(hovering -> border);
        return this;
    }
    
    public GuiBorderedRect setFillColourGetter(final GuiColourProvider.HoverColour<Integer> rectBackColour) {
        this.fillColour = rectBackColour;
        return this;
    }
    
    public GuiBorderedRect setFillColours(final int fill, final int fillHover) {
        this.setFillColourGetter(hovering -> hovering ? fillHover : fill);
        return this;
    }
    
    public GuiBorderedRect setFillColour(final int fill) {
        if (this.fillColour != null) {
            final int hover = this.fillColour.getColour(true);
            this.setFillColourGetter(hovering -> hovering ? hover : fill);
        }
        this.setFillColourGetter(hovering -> fill);
        return this;
    }
    
    public GuiBorderedRect setBorderWidth(final double borderWidth) {
        this.borderWidth = borderWidth;
        return this;
    }
    
    protected int getFillColour(final boolean hover) {
        if (this.fillColour != null) {
            return this.fillColour.getColour(hover);
        }
        if (this.borderColour != null) {
            return this.borderColour.getColour(hover);
        }
        return -1;
    }
    
    protected int getBorderColour(final boolean hover) {
        if (this.borderColour != null) {
            return this.borderColour.getColour(hover);
        }
        if (this.fillColour != null) {
            return this.fillColour.getColour(hover);
        }
        return -16777216;
    }
}
