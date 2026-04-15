// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own.inf;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import com.zeitheron.hammercore.tile.tooltip.own.IRenderableInfo;

public class StringTooltipInfo implements IRenderableInfo
{
    protected String text;
    public FontRenderer fontRenderer;
    public int color;
    public boolean dropShadow;
    
    public StringTooltipInfo(final String text) {
        this.color = -1;
        this.dropShadow = true;
        this.text = text;
        this.fontRenderer = Minecraft.func_71410_x().field_71466_p;
    }
    
    public String getText() {
        return this.text;
    }
    
    public void setText(final String text) {
        this.text = text;
    }
    
    @Override
    public int getWidth() {
        return this.fontRenderer.func_78256_a(this.getText());
    }
    
    @Override
    public int getHeight() {
        return this.fontRenderer.field_78288_b;
    }
    
    @Override
    public void render(final float x, final float y, final float partialTime) {
        this.fontRenderer.func_175065_a(this.getText(), x, y, this.color, this.dropShadow);
    }
    
    public StringTooltipInfo appendColor(final TextFormatting tf) {
        this.text = tf.toString() + this.text;
        return this;
    }
}
