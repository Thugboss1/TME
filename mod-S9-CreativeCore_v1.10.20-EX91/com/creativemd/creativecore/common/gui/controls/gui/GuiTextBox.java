// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import java.util.Iterator;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiTextBox extends GuiControl
{
    public String text;
    public int color;
    
    public GuiTextBox(final String name, final String text, final int x, final int y, final int width, final int color) {
        super(name, x, y, width, GuiTextBox.font.field_78288_b);
        this.setStyle(Style.liteStyleNoHighlight);
        this.setText(text);
        this.color = color;
    }
    
    public GuiTextBox(final String name, final String text, final int x, final int y, final int width) {
        this(name, text, x, y, width, -1);
    }
    
    public void setText(String text) {
        while (text != null && text.endsWith("\n")) {
            text = text.substring(0, text.length() - 1);
        }
        this.text = text.replace("\\n", "\n");
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        int y = 0;
        for (final String s : GuiTextBox.font.func_78271_c(this.text, width)) {
            GuiTextBox.font.func_175065_a(s, 0.0f, (float)y, this.color, true);
            y += GuiTextBox.font.field_78288_b;
        }
        this.height = y + this.getContentOffset() * 2;
    }
}
