// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import net.minecraftforge.event.world.WorldEvent;
import noppes.npcs.api.IWorld;
import net.minecraftforge.event.entity.EntityEvent;
import noppes.npcs.api.entity.IEntity;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class ForgeEvent extends CustomNPCsEvent
{
    public final Event event;
    
    public ForgeEvent(final Event event) {
        this.event = event;
    }
    
    public static class InitEvent extends ForgeEvent
    {
        public InitEvent() {
            super(null);
        }
    }
    
    @Cancelable
    public static class EntityEvent extends ForgeEvent
    {
        public final IEntity entity;
        
        public EntityEvent(final net.minecraftforge.event.entity.EntityEvent event, final IEntity entity) {
            super((Event)event);
            this.entity = entity;
        }
    }
    
    @Cancelable
    public static class WorldEvent extends ForgeEvent
    {
        public final IWorld world;
        
        public WorldEvent(final net.minecraftforge.event.world.WorldEvent event, final IWorld world) {
            super((Event)event);
            this.world = world;
        }
    }
}
