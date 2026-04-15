// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import net.minecraftforge.fml.client.config.GuiSlider;

public class Slider extends GuiSlider
{
    private String propertyKey;
    
    public Slider(final String propertyKey, final int id, final int xPos, final int yPos, final int width, final int height, final String prefix, final String suf, final double minVal, final double maxVal, final double currentVal, final boolean showDec, final boolean drawStr) {
        super(id, xPos, yPos, width, height, prefix, suf, minVal, maxVal, currentVal, showDec, drawStr);
        this.propertyKey = propertyKey;
    }
    
    public Slider(final String propertyKey, final int id, final int xPos, final int yPos, final int width, final int height, final String prefix, final String suf, final double minVal, final double maxVal, final double currentVal, final boolean showDec, final boolean drawStr, final GuiSlider.ISlider par) {
        super(id, xPos, yPos, width, height, prefix, suf, minVal, maxVal, currentVal, showDec, drawStr, par);
        this.propertyKey = propertyKey;
    }
    
    public String getPropertyKey() {
        return this.propertyKey;
    }
}
