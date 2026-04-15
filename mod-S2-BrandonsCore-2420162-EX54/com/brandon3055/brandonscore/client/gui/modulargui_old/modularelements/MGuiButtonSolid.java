// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;

public class MGuiButtonSolid extends MGuiButton
{
    public int fillColour;
    public int borderColour;
    public int borderColourHover;
    
    public MGuiButtonSolid(final IModularGui modularGui) {
        super(modularGui);
        this.fillColour = -16777216;
        this.borderColour = -11184811;
        this.borderColourHover = -8947849;
    }
    
    public MGuiButtonSolid(final IModularGui gui, final int buttonId, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, buttonId, xPos, yPos, xSize, ySize, buttonText);
        this.fillColour = -16777216;
        this.borderColour = -11184811;
        this.borderColourHover = -8947849;
    }
    
    public MGuiButtonSolid(final IModularGui gui, final String buttonName, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, buttonName, xPos, yPos, xSize, ySize, buttonText);
        this.fillColour = -16777216;
        this.borderColour = -11184811;
        this.borderColourHover = -8947849;
    }
    
    public MGuiButtonSolid(final IModularGui gui, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, xPos, yPos, xSize, ySize, buttonText);
        this.fillColour = -16777216;
        this.borderColour = -11184811;
        this.borderColourHover = -8947849;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final FontRenderer fontrenderer = mc.field_71466_p;
        String displayString = this.getDisplayString();
        if (this.trim && fontrenderer.func_78256_a(displayString) > this.xSize - 4) {
            displayString = fontrenderer.func_78269_a(displayString, this.xSize - 8) + "..";
        }
        final boolean hovered = this.isMouseOver(mouseX, mouseY);
        this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, 1.0, this.getFillColour(hovered, this.disabled), this.getBorderColour(hovered, this.disabled));
        final int l = this.getTextColour(hovered, this.disabled);
        if (this.alignment == EnumAlignment.CENTER) {
            this.drawCenteredString(fontrenderer, displayString, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
        }
        else {
            final int buffer = 1 + (this.ySize - fontrenderer.field_78288_b) / 2;
            if (this.alignment == EnumAlignment.LEFT) {
                this.drawString(fontrenderer, displayString, (float)(this.xPos + buffer), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
            }
            else {
                this.drawString(fontrenderer, displayString, (float)(this.xPos + this.xSize - buffer - fontrenderer.func_78256_a(displayString)), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public int getFillColour(final boolean hovering, final boolean disabled) {
        return this.fillColour;
    }
    
    public int getBorderColour(final boolean hovering, final boolean disabled) {
        return hovering ? this.borderColourHover : this.borderColour;
    }
    
    public MGuiButtonSolid setColours(final int fillColour, final int borderColour, final int borderColourHover) {
        this.fillColour = fillColour;
        this.borderColour = borderColour;
        this.borderColourHover = borderColourHover;
        return this;
    }
}
