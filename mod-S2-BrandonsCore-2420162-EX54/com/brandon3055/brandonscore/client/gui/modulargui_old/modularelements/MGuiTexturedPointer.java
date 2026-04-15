// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiTexturedPointer extends MGuiElementBase
{
    private int texPosX;
    private int texPosY;
    private int sliderWitdh;
    private ResourceLocation texture;
    public IMGuiListener listener;
    public double position;
    public boolean horizontal;
    private boolean isDragging;
    public int barColour;
    public int sliderColour;
    public int backFillColour;
    public int backBorderColour;
    
    protected MGuiTexturedPointer(final IModularGui modularGui) {
        super(modularGui);
        this.position = 0.0;
        this.horizontal = false;
        this.isDragging = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.backFillColour = 0;
        this.backBorderColour = 0;
    }
    
    protected MGuiTexturedPointer(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.position = 0.0;
        this.horizontal = false;
        this.isDragging = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.backFillColour = 0;
        this.backBorderColour = 0;
    }
    
    public MGuiTexturedPointer(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final int texPosX, final int texPosY, final int sliderWidth, final ResourceLocation texture) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.position = 0.0;
        this.horizontal = false;
        this.isDragging = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.backFillColour = 0;
        this.backBorderColour = 0;
        this.texPosX = texPosX;
        this.texPosY = texPosY;
        this.sliderWitdh = sliderWidth;
        this.texture = texture;
    }
    
    @Override
    public void initElement() {
        super.initElement();
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        if (this.texture != null) {
            this.bindTexture(this.texture);
        }
        if (this.horizontal) {
            final double offset = (1.0 - this.getPos()) * (this.xSize - this.sliderWitdh);
            this.drawTexturedModalRect(this.xPos + offset, this.yPos, this.texPosX, this.texPosY, this.sliderWitdh, this.ySize);
        }
        else {
            final double offset = (1.0 - this.getPos()) * (this.ySize - this.sliderWitdh);
            this.drawTexturedModalRect(this.xPos, this.yPos + offset, this.texPosX, this.texPosY, this.xSize, this.sliderWitdh);
        }
    }
    
    public MGuiTexturedPointer setColours(final int barColour, final int sliderColour) {
        this.barColour = barColour;
        this.sliderColour = sliderColour;
        return this;
    }
    
    public MGuiTexturedPointer setHorizontal(final boolean horizontal) {
        this.horizontal = horizontal;
        return this;
    }
    
    public double getPos() {
        return this.position;
    }
    
    public void setPos(double pos) {
        if (pos > 1.0) {
            pos = 1.0;
        }
        else if (pos < 0.0) {
            pos = 0.0;
        }
        this.position = pos;
    }
}
