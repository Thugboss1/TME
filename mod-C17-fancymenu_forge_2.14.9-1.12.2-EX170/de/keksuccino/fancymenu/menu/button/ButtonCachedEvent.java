// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button;

import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ButtonCachedEvent extends Event
{
    private GuiScreen screen;
    private List<ButtonData> buttonlist;
    private boolean updated;
    
    public ButtonCachedEvent(final GuiScreen screen, final List<ButtonData> buttonlist, final boolean updated) {
        this.buttonlist = buttonlist;
        this.screen = screen;
        this.updated = updated;
    }
    
    public GuiScreen getGui() {
        return this.screen;
    }
    
    public List<ButtonData> getButtonDataList() {
        return this.buttonlist;
    }
    
    public List<GuiButton> getButtonList() {
        final List<GuiButton> l = new ArrayList<GuiButton>();
        for (final ButtonData d : this.buttonlist) {
            l.add(d.getButton());
        }
        return l;
    }
    
    public boolean cacheUpdated() {
        return this.updated;
    }
    
    public boolean isCancelable() {
        return false;
    }
}
