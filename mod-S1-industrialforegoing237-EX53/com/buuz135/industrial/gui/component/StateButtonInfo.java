// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.component;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ResourceLocation;

public class StateButtonInfo
{
    private final int state;
    private final ResourceLocation texture;
    private final int textureX;
    private final int textureY;
    private final String[] tooltip;
    
    public StateButtonInfo(final int state, final ResourceLocation texture, final int textureX, final int textureY, final String[] tooltip) {
        this.state = state;
        this.texture = texture;
        this.textureX = textureX;
        this.textureY = textureY;
        this.tooltip = new String[tooltip.length];
        for (int i = 0; i < tooltip.length; ++i) {
            this.tooltip[i] = new TextComponentTranslation("conveyor.upgrade.industrialforegoing.tooltip." + tooltip[i], new Object[0]).func_150254_d();
        }
    }
    
    public int getState() {
        return this.state;
    }
    
    public ResourceLocation getTexture() {
        return this.texture;
    }
    
    public int getTextureX() {
        return this.textureX;
    }
    
    public int getTextureY() {
        return this.textureY;
    }
    
    public String[] getTooltip() {
        return this.tooltip;
    }
}
