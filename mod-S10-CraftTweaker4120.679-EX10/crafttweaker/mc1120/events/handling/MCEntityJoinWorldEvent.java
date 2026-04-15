// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.world.IWorld;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.event.EntityJoinWorldEvent;

public class MCEntityJoinWorldEvent implements EntityJoinWorldEvent
{
    private final net.minecraftforge.event.entity.EntityJoinWorldEvent event;
    
    public MCEntityJoinWorldEvent(final net.minecraftforge.event.entity.EntityJoinWorldEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
}
