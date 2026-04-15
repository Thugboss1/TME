// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.entity.IEntityItem;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.item.IItemScripted;

public class ItemEvent extends CustomNPCsEvent
{
    public IItemScripted item;
    
    public ItemEvent(final IItemScripted item) {
        this.item = item;
    }
    
    public static class InitEvent extends ItemEvent
    {
        public InitEvent(final IItemScripted item) {
            super(item);
        }
    }
    
    public static class UpdateEvent extends ItemEvent
    {
        public IPlayer player;
        
        public UpdateEvent(final IItemScripted item, final IPlayer player) {
            super(item);
            this.player = player;
        }
    }
    
    @Cancelable
    public static class SpawnEvent extends ItemEvent
    {
        public IEntityItem entity;
        
        public SpawnEvent(final IItemScripted item, final IEntityItem entity) {
            super(item);
            this.entity = entity;
        }
    }
    
    @Cancelable
    public static class TossedEvent extends ItemEvent
    {
        public IEntityItem entity;
        public IPlayer player;
        
        public TossedEvent(final IItemScripted item, final IPlayer player, final IEntityItem entity) {
            super(item);
            this.entity = entity;
            this.player = player;
        }
    }
    
    public static class PickedUpEvent extends ItemEvent
    {
        public IEntityItem entity;
        public IPlayer player;
        
        public PickedUpEvent(final IItemScripted item, final IPlayer player, final IEntityItem entity) {
            super(item);
            this.entity = entity;
            this.player = player;
        }
    }
    
    @Cancelable
    public static class InteractEvent extends ItemEvent
    {
        public final int type;
        public final Object target;
        public IPlayer player;
        
        public InteractEvent(final IItemScripted item, final IPlayer player, final int type, final Object target) {
            super(item);
            this.type = type;
            this.target = target;
            this.player = player;
        }
    }
    
    @Cancelable
    public static class AttackEvent extends ItemEvent
    {
        public final int type;
        public final Object target;
        public IPlayer player;
        
        public AttackEvent(final IItemScripted item, final IPlayer player, final int type, final Object target) {
            super(item);
            this.type = type;
            this.target = target;
            this.player = player;
        }
    }
}
