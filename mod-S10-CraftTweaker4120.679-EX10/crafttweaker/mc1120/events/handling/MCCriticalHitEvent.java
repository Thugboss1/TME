// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.event.CriticalHitEvent;

public class MCCriticalHitEvent implements CriticalHitEvent
{
    private net.minecraftforge.event.entity.player.CriticalHitEvent event;
    
    public MCCriticalHitEvent(final net.minecraftforge.event.entity.player.CriticalHitEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getTarget() {
        return CraftTweakerMC.getIEntity(this.event.getTarget());
    }
    
    @Override
    public float getDamageModifier() {
        return this.event.getDamageModifier();
    }
    
    @Override
    public void setDamageModifier(final float modifier) {
        this.event.setDamageModifier(modifier);
    }
    
    @Override
    public float getOldDamageModifier() {
        return this.event.getOldDamageModifier();
    }
    
    @Override
    public boolean isVanillaCrit() {
        return this.event.isVanillaCritical();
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
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
