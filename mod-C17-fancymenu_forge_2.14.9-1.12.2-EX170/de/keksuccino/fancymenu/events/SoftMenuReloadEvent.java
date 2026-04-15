// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.events;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.eventhandler.Event;

public class SoftMenuReloadEvent extends Event
{
    public GuiScreen screen;
    
    public SoftMenuReloadEvent(final GuiScreen screen) {
        this.screen = screen;
    }
    
    public boolean isCancelable() {
        return false;
    }
}
