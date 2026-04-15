// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityXp;
import crafttweaker.api.event.PlayerPickupXpEvent;

public class MCPlayerPickupXpEvent implements PlayerPickupXpEvent
{
    private final net.minecraftforge.event.entity.player.PlayerPickupXpEvent event;
    
    public MCPlayerPickupXpEvent(final net.minecraftforge.event.entity.player.PlayerPickupXpEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntityXp getEntityXp() {
        return CraftTweakerMC.getIEntityXp(this.event.getOrb());
    }
    
    @Override
    public float getXp() {
        return (float)this.event.getOrb().func_70526_d();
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
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
