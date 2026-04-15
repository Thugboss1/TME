// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.integration;

import java.awt.Rectangle;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class WidgetTarget implements IGhostIngredientHandler.Target<Object>
{
    private final Widget widget;
    
    public WidgetTarget(final Widget w) {
        this.widget = w;
    }
    
    public Rectangle getArea() {
        return new Rectangle(this.widget.getX(), this.widget.getY(), this.widget.width, this.widget.height);
    }
    
    public void accept(final Object ingredient) {
        this.widget.acceptGhostIngredient(ingredient);
    }
}
