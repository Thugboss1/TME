// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;

public interface IOpenableGui extends Runnable
{
    void openGui();
    
    default void openGuiLater() {
        ClientUtils.runLater(this);
    }
    
    default void closeGui() {
        this.closeGui(true);
    }
    
    default void closeGui(final boolean openPrevScreen) {
    }
    
    default void openContextMenu(@Nullable final Panel panel) {
        if (this instanceof Widget) {
            ((Widget)this).getGui().openContextMenu(panel);
        }
    }
    
    default void closeContextMenu() {
        if (this instanceof Widget) {
            ((Widget)this).getGui().closeContextMenu();
        }
        else {
            this.openContextMenu(null);
        }
    }
    
    default void run() {
        this.openGui();
    }
}
