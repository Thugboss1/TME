// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.event;

import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.EntityEvent;

@Event.HasResult
public class EntityInOuterLandsEvent extends EntityEvent
{
    public EntityInOuterLandsEvent(final Entity entity) {
        super(entity);
    }
}
