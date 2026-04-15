// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.events;

import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.common.eventhandler.Event;

public class PlayWidgetClickSoundEvent extends Event
{
    private GuiButton widget;
    
    public PlayWidgetClickSoundEvent(final GuiButton widget) {
        this.widget = widget;
    }
    
    public boolean isCancelable() {
        return true;
    }
    
    public GuiButton getWidget() {
        return this.widget;
    }
    
    public static class Pre extends PlayWidgetClickSoundEvent
    {
        public Pre(final GuiButton widget) {
            super(widget);
        }
    }
    
    public static class Post extends PlayWidgetClickSoundEvent
    {
        public Post(final GuiButton widget) {
            super(widget);
        }
        
        @Override
        public boolean isCancelable() {
            return false;
        }
    }
}
