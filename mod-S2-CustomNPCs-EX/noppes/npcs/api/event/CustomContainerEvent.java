// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.IContainer;

public class CustomContainerEvent extends CustomNPCsEvent
{
    public final IContainer container;
    public final IPlayer player;
    
    public CustomContainerEvent(final IPlayer player, final IContainer container) {
        this.container = container;
        this.player = player;
    }
    
    public static class CloseEvent extends CustomContainerEvent
    {
        public CloseEvent(final IPlayer player, final IContainer container) {
            super(player, container);
        }
    }
    
    public static class SlotClickedEvent extends CustomContainerEvent
    {
        public IItemStack slotItem;
        public IItemStack heldItem;
        public final int slot;
        
        public SlotClickedEvent(final IPlayer player, final IContainer container, final int slotId, final IItemStack slotItem, final IItemStack heldItem) {
            super(player, container);
            this.slotItem = slotItem;
            this.heldItem = heldItem;
            this.slot = slotId;
        }
    }
}
