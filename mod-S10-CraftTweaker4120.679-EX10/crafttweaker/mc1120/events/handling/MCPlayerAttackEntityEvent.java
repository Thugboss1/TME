// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import crafttweaker.api.event.PlayerAttackEntityEvent;

public class MCPlayerAttackEntityEvent implements PlayerAttackEntityEvent
{
    private final AttackEntityEvent event;
    
    public MCPlayerAttackEntityEvent(final AttackEntityEvent event) {
        this.event = event;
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
    public IEntity getTarget() {
        return CraftTweakerMC.getIEntity(this.event.getTarget());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
