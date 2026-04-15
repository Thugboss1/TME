// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.TextField;

public class TextFieldDisabledButton extends TextField
{
    public TextFieldDisabledButton(final Panel panel, final String text) {
        super(panel);
        this.addFlags(36);
        this.setText(text);
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
}
