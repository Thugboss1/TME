// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.MinecartInteractEvent;

public class MCMinecartInteractEvent implements MinecartInteractEvent
{
    private net.minecraftforge.event.entity.minecart.MinecartInteractEvent event;
    
    public MCMinecartInteractEvent(final net.minecraftforge.event.entity.minecart.MinecartInteractEvent event) {
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getPlayer());
    }
    
    @Override
    public IItemStack getItem() {
        return CraftTweakerMC.getIItemStack(this.event.getItem());
    }
    
    @Override
    public String getHand() {
        return String.valueOf(this.event.getHand());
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
}
