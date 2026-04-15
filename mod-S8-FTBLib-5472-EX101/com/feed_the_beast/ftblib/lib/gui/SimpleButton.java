// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public class SimpleButton extends Button
{
    private final Callback consumer;
    
    public SimpleButton(final Panel panel, final String text, final Icon icon, final Callback c) {
        super(panel, text, icon);
        this.consumer = c;
    }
    
    @Override
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    @Override
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        this.consumer.onClicked(this, button);
    }
    
    public interface Callback
    {
        void onClicked(final SimpleButton p0, final MouseButton p1);
    }
}
