// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiBackground extends MGuiElementBase
{
    public int textureX;
    public int textureY;
    public int textureSizeX;
    public int textureSizeY;
    public String texture;
    
    public MGuiBackground(final IModularGui modularGui, final int xPos, final int yPos, final int textureX, final int textureY, final int xSize, final int ySize, final String texture) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.textureSizeX = 256;
        this.textureSizeY = 256;
        this.textureX = textureX;
        this.textureY = textureY;
        this.texture = texture;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        ResourceHelperBC.bindTexture(ResourceHelperBC.getResourceRAW(this.texture));
        this.drawModalRectWithCustomSizedTexture(this.xPos, this.yPos, this.textureX, this.textureY, this.xSize, this.ySize, this.textureSizeX, this.textureSizeY);
    }
    
    public MGuiBackground setTexturePos(final int textureX, final int textureY) {
        this.textureX = textureX;
        this.textureY = textureY;
        return this;
    }
    
    public MGuiBackground setTextureSize(final int textureSize) {
        return this.setTextureSize(textureSize, textureSize);
    }
    
    public MGuiBackground setTexture(final String texture) {
        this.texture = texture;
        return this;
    }
    
    public MGuiBackground setTextureSize(final int textureSizeX, final int textureSizeY) {
        this.textureSizeX = textureSizeX;
        this.textureSizeY = textureSizeY;
        return this;
    }
    
    public static MGuiBackground newGenericBackground(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        return new MGuiBackground(modularGui, xPos, yPos, 0, 0, xSize, ySize, "") {
            @Override
            public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                ResourceHelperBC.bindTexture(ResourceHelperBC.getResourceRAW("brandonscore:textures/gui/base_gui.png"));
                this.drawTexturedModalRect(this.xPos, this.yPos, 0, 0, this.xSize / 2, this.ySize / 2);
                this.drawTexturedModalRect(this.xPos + this.xSize / 2, this.yPos, 255 - this.xSize / 2, 0, this.xSize / 2, this.ySize / 2);
                this.drawTexturedModalRect(this.xPos, this.yPos + this.ySize / 2, 0, 255 - this.ySize / 2, this.xSize / 2, this.ySize / 2);
                this.drawTexturedModalRect(this.xPos + this.xSize / 2, this.yPos + this.ySize / 2, 255 - this.xSize / 2, 255 - this.ySize / 2, this.xSize / 2, this.ySize / 2);
            }
        };
    }
}
