// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.world.IWorld;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.event.EntityMountEvent;

public class MCEntityMountEvent implements EntityMountEvent
{
    private net.minecraftforge.event.entity.EntityMountEvent event;
    
    public MCEntityMountEvent(final net.minecraftforge.event.entity.EntityMountEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getMountingEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntityMounting());
    }
    
    @Override
    public IEntity getMountedEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntityBeingMounted());
    }
    
    @Override
    public boolean isMounting() {
        return this.event.isMounting();
    }
    
    @Override
    public boolean isDismounting() {
        return this.event.isDismounting();
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorldObj());
    }
    
    @Override
    public IEntity getEntity() {
        return this.getMountedEntity();
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
