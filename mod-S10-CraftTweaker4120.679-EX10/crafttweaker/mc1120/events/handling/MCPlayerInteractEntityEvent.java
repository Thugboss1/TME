// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import crafttweaker.api.event.PlayerInteractEntityEvent;

public class MCPlayerInteractEntityEvent extends MCPlayerInteractEvent implements PlayerInteractEntityEvent
{
    private final net.minecraftforge.event.entity.player.PlayerInteractEvent.EntityInteract event;
    
    public MCPlayerInteractEntityEvent(final net.minecraftforge.event.entity.player.PlayerInteractEvent.EntityInteract event) {
        super((net.minecraftforge.event.entity.player.PlayerInteractEvent)event);
        this.event = event;
    }
    
    @Override
    public IEntity getTarget() {
        return CraftTweakerMC.getIEntity(this.event.getTarget());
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
