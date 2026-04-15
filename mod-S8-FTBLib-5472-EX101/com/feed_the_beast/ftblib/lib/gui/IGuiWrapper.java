// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

public interface IGuiWrapper extends IOpenableGui
{
    GuiBase getGui();
    
    default void openGui() {
        this.getGui().openGui();
    }
    
    default void closeGui(final boolean openPrevScreen) {
        this.getGui().closeGui(openPrevScreen);
    }
}
