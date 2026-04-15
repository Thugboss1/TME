// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class ColorWidget extends Widget
{
    public final Color4I color;
    public Color4I mouseOverColor;
    
    public ColorWidget(final Panel panel, final Color4I c, @Nullable final Color4I m) {
        super(panel);
        this.color = c;
        this.mouseOverColor = m;
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        ((this.mouseOverColor != null && this.isMouseOver()) ? this.mouseOverColor : this.color).draw(x, y, w, h);
    }
}
