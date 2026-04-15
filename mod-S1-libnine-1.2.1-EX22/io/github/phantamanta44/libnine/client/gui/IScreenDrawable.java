// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui;

import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public interface IScreenDrawable
{
    public static final int DEF_TEXT_COL = 4210752;
    
    void addComponent(final GuiComponent p0);
    
    void drawBackground(final float p0, final int p1, final int p2);
    
    void drawForeground(final float p0, final int p1, final int p2);
    
    void drawOverlay(final float p0, final int p1, final int p2);
}
