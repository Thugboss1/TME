// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraftforge.event.entity.EntityMobGriefingEvent;
import crafttweaker.api.event.MobGriefingEvent;

public class MCMobGriefingEvent implements MobGriefingEvent
{
    private EntityMobGriefingEvent event;
    
    public MCMobGriefingEvent(final EntityMobGriefingEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
    
    @Override
    public String getResult() {
        return String.valueOf(this.event.getResult());
    }
    
    @Override
    public void setDenied() {
        this.event.setResult(Event.Result.DENY);
    }
    
    @Override
    public void setDefault() {
        this.event.setResult(Event.Result.DEFAULT);
    }
    
    @Override
    public void setAllowed() {
        this.event.setResult(Event.Result.ALLOW);
    }
}
