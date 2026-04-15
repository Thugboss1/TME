// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.event.ArrowLooseEvent;

public class MCArrowLooseEvent implements ArrowLooseEvent
{
    private final net.minecraftforge.event.entity.player.ArrowLooseEvent event;
    
    public MCArrowLooseEvent(final net.minecraftforge.event.entity.player.ArrowLooseEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getBow() {
        return CraftTweakerMC.getIItemStack(this.event.getBow());
    }
    
    @Override
    public void setCharge(final int charge) {
        this.event.setCharge(charge);
    }
    
    @Override
    public int getCharge() {
        return this.event.getCharge();
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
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
