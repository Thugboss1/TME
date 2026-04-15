// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiBorderedRect extends MGuiElementBase
{
    public int fillColour;
    public int borderColour;
    public int borderWidth;
    
    public MGuiBorderedRect(final IModularGui modularGui) {
        super(modularGui);
        this.fillColour = -16777216;
        this.borderColour = -1;
        this.borderWidth = 1;
    }
    
    public MGuiBorderedRect(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.fillColour = -16777216;
        this.borderColour = -1;
        this.borderWidth = 1;
    }
    
    public MGuiBorderedRect(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.fillColour = -16777216;
        this.borderColour = -1;
        this.borderWidth = 1;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, this.borderWidth, this.fillColour, this.borderColour);
    }
    
    public MGuiBorderedRect setFillColour(final int fillColour) {
        this.fillColour = fillColour;
        return this;
    }
    
    public MGuiBorderedRect setBorderColour(final int borderColour) {
        this.borderColour = borderColour;
        return this;
    }
    
    public MGuiBorderedRect setBorderWidth(final int borderWidth) {
        this.borderWidth = borderWidth;
        return this;
    }
}
