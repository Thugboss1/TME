// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own.inf;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.FontRenderer;

public class TranslationTooltipInfo extends StringTooltipInfo
{
    public FontRenderer fontRenderer;
    public int color;
    public boolean dropShadow;
    protected String colors;
    
    public TranslationTooltipInfo(final String i18n) {
        super(i18n);
        this.color = -1;
        this.dropShadow = true;
        this.colors = "";
    }
    
    @Override
    public String getText() {
        return this.colors + I18n.func_135052_a(this.text, new Object[0]);
    }
    
    @Override
    public StringTooltipInfo appendColor(final TextFormatting tf) {
        this.colors = tf + this.colors;
        return this;
    }
}
