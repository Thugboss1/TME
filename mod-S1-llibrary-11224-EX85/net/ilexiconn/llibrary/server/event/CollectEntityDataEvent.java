// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.event;

import net.ilexiconn.llibrary.server.capability.IEntityData;
import java.util.Collection;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.Event;

public class CollectEntityDataEvent extends Event
{
    private final Entity entity;
    private final Collection<IEntityData> data;
    
    public CollectEntityDataEvent(final Entity entity, final Collection<IEntityData> data) {
        this.entity = entity;
        this.data = data;
    }
    
    public <T extends Entity> void registerData(final IEntityData<T> data) {
        this.data.add(data);
    }
    
    public Entity getEntity() {
        return this.entity;
    }
}
