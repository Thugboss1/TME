// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.gui.controls;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;

public class GuiTextNumeric extends GuiTextField
{
    int max;
    
    public GuiTextNumeric(final int id, final FontRenderer font, final int x, final int y, final int width, final int height, final int max) {
        super(id, font, x, y, width, height);
        this.max = Integer.MAX_VALUE;
        this.max = max;
    }
    
    public void func_146191_b(final String textToWrite) {
        final String oldValue = this.func_146179_b();
        super.func_146191_b(textToWrite);
        String fixed = this.func_146179_b().replaceAll("[^\\d]", "");
        if (!fixed.isEmpty()) {
            final int newValue = Integer.parseInt(fixed);
            if (newValue > this.max) {
                fixed = oldValue;
            }
        }
        this.func_146180_a(fixed);
    }
}
