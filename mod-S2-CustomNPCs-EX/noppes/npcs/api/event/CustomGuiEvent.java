// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.gui.ICustomGui;
import noppes.npcs.api.entity.IPlayer;

public class CustomGuiEvent extends CustomNPCsEvent
{
    public final IPlayer player;
    public final ICustomGui gui;
    
    public CustomGuiEvent(final IPlayer player, final ICustomGui gui) {
        this.player = player;
        this.gui = gui;
    }
    
    public static class CloseEvent extends CustomGuiEvent
    {
        public CloseEvent(final IPlayer player, final ICustomGui gui) {
            super(player, gui);
        }
    }
    
    public static class ButtonEvent extends CustomGuiEvent
    {
        public final int buttonId;
        
        public ButtonEvent(final IPlayer player, final ICustomGui gui, final int buttonId) {
            super(player, gui);
            this.buttonId = buttonId;
        }
    }
    
    public static class SlotEvent extends CustomGuiEvent
    {
        public final int slotId;
        public final IItemStack stack;
        
        public SlotEvent(final IPlayer player, final ICustomGui gui, final int slotId, final IItemStack stack) {
            super(player, gui);
            this.slotId = slotId;
            this.stack = stack;
        }
    }
    
    public static class ScrollEvent extends CustomGuiEvent
    {
        public final int scrollId;
        public final String[] selection;
        public final boolean doubleClick;
        public final int scrollIndex;
        
        public ScrollEvent(final IPlayer player, final ICustomGui gui, final int scrollId, final int scrollIndex, final String[] selection, final boolean doubleClick) {
            super(player, gui);
            this.scrollId = scrollId;
            this.selection = selection;
            this.doubleClick = doubleClick;
            this.scrollIndex = scrollIndex;
        }
    }
}
