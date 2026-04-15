// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.events;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.eventhandler.Event;

public class GuiInitCompletedEvent extends Event
{
    protected GuiScreen screen;
    
    public GuiInitCompletedEvent(final GuiScreen screen) {
        this.screen = screen;
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public GuiScreen getGui() {
        return this.screen;
    }
}
