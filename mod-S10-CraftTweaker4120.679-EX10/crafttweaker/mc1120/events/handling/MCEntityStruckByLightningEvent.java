// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraft.entity.Entity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.event.EntityStruckByLightningEvent;

public class MCEntityStruckByLightningEvent implements EntityStruckByLightningEvent
{
    private final net.minecraftforge.event.entity.EntityStruckByLightningEvent event;
    
    public MCEntityStruckByLightningEvent(final net.minecraftforge.event.entity.EntityStruckByLightningEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getLightning() {
        return CraftTweakerMC.getIEntity((Entity)this.event.getLightning());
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
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
}
