// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui;

import org.lwjgl.util.Color;

public class Rect
{
    public int minX;
    public int minY;
    public int maxX;
    public int maxY;
    
    public Rect(final Rect rect) {
        this(rect.minX, rect.minY, rect.maxX, rect.maxY);
    }
    
    public Rect(final int minX, final int minY, final int maxX, final int maxY) {
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }
    
    public Rect mergeRects(final Rect otherRect) {
        return new Rect(Math.max(this.minX, otherRect.minX), Math.max(this.minY, otherRect.minY), Math.min(this.maxX, otherRect.maxX), Math.min(this.maxY, otherRect.maxY));
    }
    
    public void renderRect(final GuiRenderHelper helper, final Color color) {
        helper.renderColorPlate(this.minX, this.minY, color, this.maxX, this.maxY);
    }
    
    public Rect getOffsetRect(final int x, final int y) {
        return new Rect(this.minX + x, this.minY + y, this.maxX + x, this.maxY + y);
    }
    
    public void scale(final float scale) {
        if (scale == 1.0f) {
            return;
        }
        this.minX *= (int)scale;
        this.minY *= (int)scale;
        this.maxX *= (int)scale;
        this.maxY *= (int)scale;
    }
}
