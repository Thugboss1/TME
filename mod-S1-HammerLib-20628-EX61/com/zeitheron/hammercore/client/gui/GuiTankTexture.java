// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui;

import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;

public class GuiTankTexture
{
    public final int width;
    public final int height;
    public final int tankColor;
    
    public GuiTankTexture(final int width, final int height) {
        this(width, height, -8454144);
    }
    
    public GuiTankTexture(final int width, final int height, final int tankColor) {
        this.tankColor = tankColor;
        this.width = width;
        this.height = height;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public void draw(final int xOffset, final int yOffset) {
        final int totalLines = this.height / 5;
        final int half = totalLines / 2;
        GL11.glDisable(3553);
        for (int l = 1; l < totalLines; ++l) {
            RenderUtil.drawColoredModalRect(xOffset, yOffset + l * 5, this.width / ((l == half) ? 1 : 2), 1.0, this.tankColor);
        }
        GL11.glEnable(3553);
    }
}
