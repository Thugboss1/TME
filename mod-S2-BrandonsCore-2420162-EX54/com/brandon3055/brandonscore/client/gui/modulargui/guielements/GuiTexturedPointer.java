// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiTexturedPointer extends MGuiElementBase<GuiTexturedPointer>
{
    private int texPosX;
    private int texPosY;
    private int sliderWitdh;
    private ResourceLocation texture;
    public IGuiEventListener listener;
    public double position;
    public boolean horizontal;
    public int barColour;
    public int sliderColour;
    
    protected GuiTexturedPointer() {
        this.position = 0.0;
        this.horizontal = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
    }
    
    protected GuiTexturedPointer(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.position = 0.0;
        this.horizontal = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
    }
    
    public GuiTexturedPointer(final int xPos, final int yPos, final int xSize, final int ySize, final int texPosX, final int texPosY, final int sliderWidth, final ResourceLocation texture) {
        super(xPos, yPos, xSize, ySize);
        this.position = 0.0;
        this.horizontal = false;
        this.barColour = -16777216;
        this.sliderColour = -1;
        this.texPosX = texPosX;
        this.texPosY = texPosY;
        this.sliderWitdh = sliderWidth;
        this.texture = texture;
    }
    
    @Override
    public void addChildElements() {
        super.addChildElements();
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        if (this.texture != null) {
            this.bindTexture(this.texture);
        }
        if (this.horizontal) {
            final double offset = (1.0 - this.getPos()) * (this.xSize() - this.sliderWitdh);
            this.drawTexturedModalRect(this.xPos() + offset, this.yPos(), this.texPosX, this.texPosY, this.sliderWitdh, this.ySize());
        }
        else {
            final double offset = (1.0 - this.getPos()) * (this.ySize() - this.sliderWitdh);
            this.drawTexturedModalRect(this.xPos(), this.yPos() + offset, this.texPosX, this.texPosY, this.xSize(), this.sliderWitdh);
        }
    }
    
    public GuiTexturedPointer setColours(final int barColour, final int sliderColour) {
        this.barColour = barColour;
        this.sliderColour = sliderColour;
        return this;
    }
    
    public GuiTexturedPointer setHorizontal(final boolean horizontal) {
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
